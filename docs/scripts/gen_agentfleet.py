# -*- coding: utf-8 -*-
"""Agent Fleet Console 一键生成脚本（码匠代码生成器 V9.4+）。

改进点（相对 skillhub）：
- 在 run 之前用 SQL 显式锁定端口 8142/9042，避免抢占现有 8141/9041。
- 在 run 之前就创建并确认完整 SPEC（含 per-table 全量列名 + enums），一次跑通，无需重跑。

用法：NODE_OPTIONS= python gen_agentfleet.py
前提：平台 8120 已启动，AI stub 18080 已启动。
流程：login -> ddl-preview -> create -> prepare-db -> 锁端口 -> 建 SPEC -> 确认 -> run -> 轮询 14 步。
"""
import json
import subprocess
import time
import urllib.request
from datetime import datetime

BASE = "http://127.0.0.1:8120"
MYSQL = r"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql.exe"
DATA = r"D:/workspace/xyh-devbranch/agentfleet_tables.json"
OUT = r"D:/workspace/xyh-devbranch/agentfleet_generated_result.json"
PID_FILE = r"D:/workspace/xyh-devbranch/agentfleet_pipeline_id.json"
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
    cfg = json.load(open(DATA, encoding="utf-8"))
    tables = []
    for dom in cfg["domains"]:
        for t in dom["tables"]:
            cols = [{"name": c[0], "type": c[1], "comment": c[2], "pk": False} for c in t["columns"]]
            tables.append({"tableName": t["tableName"], "tableComment": t["tableComment"], "columns": cols})
    log("tables=%d (domains=%d)" % (len(tables), len(cfg["domains"])))

    token = unwrap(call("POST", "/auth/login", {"username": "admin", "password": "admin123"}), "login")["token"]
    log("login OK")

    # ③ ddl-preview
    preview = unwrap(call("POST", "/gen/pipeline/ddl-preview",
                          {"dbName": cfg["dbName"], "tables": tables}, token, timeout=120), "ddl-preview")
    ddl = preview.get("ddl") or ""
    log("ddl-preview OK: %d chars" % len(ddl))
    with open(r"D:/workspace/xyh-devbranch/agentfleet_ddl_preview.sql", "w", encoding="utf-8") as f:
        f.write(ddl)

    # ④ create
    created = unwrap(call("POST", "/gen/pipeline", {
        "systemName": cfg["systemName"], "systemDesc": cfg["systemDesc"], "dbName": cfg["dbName"],
        "mode": "ai", "seedMode": "rule", "tables": tables,
    }, token, timeout=60), "create")
    pid = created["id"]
    with open(PID_FILE, "w", encoding="utf-8") as f:
        json.dump({"pipelineId": pid, "pipelineNo": created.get("pipelineNo"),
                   "dbName": cfg["dbName"], "systemName": cfg["systemName"]}, f, ensure_ascii=False, indent=2)
    log("create OK: id=%s no=%s status=%s" % (pid, created.get("pipelineNo"), created.get("status")))

    # prepare-db
    prep = unwrap(call("POST", "/gen/pipeline/%s/prepare-db" % pid, {"tables": tables}, token, timeout=600), "prepare-db")
    log("prepare-db OK: projectId=%s dbName=%s tableCount=%s imported=%s failedStmt=%s blockedStmt=%s" % (
        prep.get("projectId"), prep.get("dbName"), prep.get("tableCount"),
        prep.get("importedTableCount"), prep.get("failedStatementCount"), prep.get("blockedStatementCount")))

    detail = unwrap(call("GET", "/gen/pipeline/%s" % pid, token=token), "detail")
    project_id = int(detail.get("projectId"))
    log("projectId=%s status=%s" % (project_id, detail.get("status")))

    # 锁端口（run 之前，allocatePort 见非 null 就不重分配）
    log("锁定端口 backend=%d frontend=%d" % (BACKEND_PORT, FRONTEND_PORT))
    sql("UPDATE gen_platform.gen_pipeline SET backend_port=%d, frontend_port=%d, backend_pid=NULL, frontend_pid=NULL WHERE id=%s"
        % (BACKEND_PORT, FRONTEND_PORT, pid))

    # 构建完整 SPEC（以 gen_table_column 实际列为准）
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

    # run 流水线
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
