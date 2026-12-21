# -*- coding: utf-8 -*-
"""Agent Fleet Console 续跑：从已 prepare-db 的流水线继续（锁端口+建SPEC+run+轮询）。"""
import json
import subprocess
import time
import urllib.request
from datetime import datetime

BASE = "http://127.0.0.1:8120"
MYSQL = r"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql.exe"
PID_FILE = r"D:/workspace/xyh-devbranch/agentfleet_pipeline_id.json"
DATA = r"D:/workspace/xyh-devbranch/agentfleet_tables.json"
OUT = r"D:/workspace/xyh-devbranch/agentfleet_generated_result.json"
BACKEND_PORT = 8142
FRONTEND_PORT = 9042

opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))


def log(msg):
    print("[%s] %s" % (datetime.now().strftime("%H:%M:%S"), msg), flush=True)


def call(method, path, body=None, token=None, timeout=120):
    data = json.dumps(body, ensure_ascii=False).encode("utf-8") if body is not None else None
    headers = {"Content-Type": "application/json;charset=UTF-8"}
    if token:
        headers["Authorization"] = "Bearer " + token
    req = urllib.request.Request(BASE + path, data=data, headers=headers, method=method)
    with opener.open(req, timeout=timeout) as r:
        return json.loads(r.read().decode("utf-8"))


def unwrap(resp, label):
    if resp.get("code") != 200:
        raise RuntimeError("%s 失败: %s" % (label, json.dumps(resp, ensure_ascii=False)[:800]))
    return resp.get("data")


def sql(q):
    out = subprocess.check_output(
        [MYSQL, "-uroot", "-proot", "-N", "-B", "--default-character-set=utf8mb4", "-e", q],
        stderr=subprocess.DEVNULL).decode("utf-8")
    return [line.split("\t") for line in out.strip().splitlines() if line.strip()]


def main():
    token = unwrap(call("POST", "/auth/login", {"username": "admin", "password": "admin123"}), "login")["token"]
    meta = json.load(open(PID_FILE, encoding="utf-8"))
    pid = meta["pipelineId"]
    detail = unwrap(call("GET", "/gen/pipeline/%s" % pid, token=token), "detail")
    project_id = int(detail.get("projectId"))
    log("pipeline=%s projectId=%s status=%s" % (pid, project_id, detail.get("status")))

    # 锁端口
    log("锁定端口 backend=%d frontend=%d" % (BACKEND_PORT, FRONTEND_PORT))
    sql("UPDATE gen_platform.gen_pipeline SET backend_port=%d, frontend_port=%d, backend_pid=NULL, frontend_pid=NULL WHERE id=%s"
        % (BACKEND_PORT, FRONTEND_PORT, pid))

    # 完整 SPEC
    rows = sql("SELECT t.table_name, c.column_name FROM gen_platform.gen_table t "
               "JOIN gen_platform.gen_table_column c ON c.table_id = t.id AND c.deleted = 0 "
               "WHERE t.project_id = %d AND t.deleted = 0 ORDER BY t.id, c.sort" % project_id)
    fields_by_table = {}
    for tn, cn in rows:
        fields_by_table.setdefault(tn, []).append(cn)
    enums = [r[0] for r in sql(
        "SELECT DISTINCT c.dict_type FROM gen_platform.gen_table_column c "
        "JOIN gen_platform.gen_table t ON c.table_id = t.id "
        "WHERE t.project_id = %d AND c.deleted = 0 AND c.dict_type IS NOT NULL AND c.dict_type <> ''" % project_id)]
    log("SPEC tables=%d total_fields=%d enums=%s" % (len(fields_by_table), len(rows), enums))

    cfg = json.load(open(DATA, encoding="utf-8"))
    domain_of = {}
    for dom in cfg["domains"]:
        for t in dom["tables"]:
            domain_of[t["tableName"]] = dom["name"]
    spec_tables = [{"name": tn, "fields": fields_by_table[tn],
                    "sourceRef": "spec §二 " + domain_of.get(tn, "")} for tn in sorted(fields_by_table)]
    structured = {"systemName": cfg["systemName"], "tables": spec_tables, "enums": enums}
    content_md = ("# Agent Fleet Console 规格\n\n"
                  "多智能体编排与成本治理平台，11 个业务域、39 张业务表：\n"
                  + "\n".join("- %s（%d 张表）" % (d["name"], len(d["tables"])) for d in cfg["domains"]))

    saved = unwrap(call("POST", "/gen/spec/save", {
        "projectId": project_id, "artifactType": "SPEC",
        "title": "Agent Fleet Console 规格（含表字段清单）",
        "contentMd": content_md,
        "structuredJson": json.dumps(structured, ensure_ascii=False),
    }, token=token), "spec-save")
    sid = saved["id"]
    unwrap(call("POST", "/gen/spec/confirm/%s" % sid, {}, token=token), "spec-confirm")
    log("SPEC 已创建并确认 id=%s" % sid)

    run = unwrap(call("POST", "/gen/pipeline/%s/run" % pid, {}, token, timeout=60), "run")
    log("run OK: status=%s" % run.get("status"))

    last, final = {}, None
    start = time.time()
    while time.time() - start < 5400:
        d = unwrap(call("GET", "/gen/pipeline/%s" % pid, token=token, timeout=30), "detail")
        changed = []
        for s in d.get("steps") or []:
            key, cur = s.get("stepKey"), s.get("status")
            if last.get(key) != cur:
                changed.append("%s=%s" % (key, cur))
                last[key] = cur
        if changed:
            log("steps: " + ", ".join(changed))
        if d.get("status") in ("success", "failed", "stopped"):
            final = d
            log("FINAL status=%s failReason=%s currentStep=%s" % (d["status"], d.get("failReason"), d.get("currentStep")))
            log("frontendUrl=%s backendPort=%s frontendPort=%s" % (
                d.get("frontendUrl"), d.get("backendPort"), d.get("frontendPort")))
            break
        time.sleep(5)
    else:
        log("!! 轮询超时")

    with open(OUT, "w", encoding="utf-8") as f:
        json.dump({"config": cfg, "specId": sid, "pipeline": final}, f, ensure_ascii=False, indent=2)
    log("result -> " + OUT)
    return 0 if final and final.get("status") == "success" else 1


if __name__ == "__main__":
    raise SystemExit(main())
