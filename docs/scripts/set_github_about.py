"""设置 GitHub 仓库的 About 描述与 Topics（提升搜索与发现曝光）。

用法：
    # 方式一：环境变量（推荐，token 不进命令行历史）
    GH_TOKEN=github_pat_xxx python docs/scripts/set_github_about.py

    # 方式二：命令行参数（临时使用）
    python docs/scripts/set_github_about.py --token github_pat_xxx

    # 预览将要设置的内容，不发起任何写入
    python docs/scripts/set_github_about.py --dry-run

Token 只从环境变量或命令行读取，不写入任何文件。所需权限：
Fine-grained token 的 Contents(write) + Metadata(read)，或 classic token 的 public_repo。
"""
import argparse
import json
import os
import sys
import urllib.error
import urllib.request

REPO = "hustxia/agent_fleet_console"
API = "https://api.github.com"

# About 描述：前 160 字符会出现在 GitHub 搜索结果里，关键词前置
DESCRIPTION = (
    "Multi-agent orchestration console — manage agent fleets, task scheduling, "
    "budget & LLM cost governance, approvals, model routing and audit compliance. "
    "Spring Boot 3 + Vue 3 full-stack admin, 11 domains / 39 pages / 39 tables."
)

# Topics：GitHub 内部搜索与"相关仓库"推荐的主要入口，最多 20 个
TOPICS = [
    "ai-agent", "multi-agent", "agent-orchestration", "agent-fleet",
    "llm-ops", "llm-cost", "task-scheduling", "approval-workflow",
    "model-routing", "tool-registry", "mcp-server", "ai-observability",
    "admin-dashboard", "spring-boot", "springboot", "vue3", "vite",
    "element-plus", "mybatis-plus", "developer-tools",
]


def parse_args():
    p = argparse.ArgumentParser(description="设置 GitHub 仓库 About 与 Topics")
    p.add_argument("--token", default=os.environ.get("GH_TOKEN", "").strip(),
                   help="GitHub PAT（默认读 GH_TOKEN 环境变量）")
    p.add_argument("--dry-run", action="store_true",
                   help="只预览将要设置的内容，不写入")
    return p.parse_args()


def call(token, method, path, payload=None):
    data = json.dumps(payload).encode("utf-8") if payload is not None else None
    req = urllib.request.Request(API + path, data=data, method=method)
    req.add_header("Authorization", "Bearer " + token)
    req.add_header("Accept", "application/vnd.github+json")
    req.add_header("X-GitHub-Api-Version", "2022-11-28")
    req.add_header("User-Agent", "agentfleet-about-setter")
    if data is not None:
        req.add_header("Content-Type", "application/json; charset=utf-8")
    try:
        with urllib.request.urlopen(req, timeout=30) as resp:
            body = resp.read().decode("utf-8")
            return json.loads(body) if body else {}
    except urllib.error.HTTPError as e:
        detail = e.read().decode("utf-8", "replace")
        sys.exit(f"HTTP {e.code} {method} {path}: {detail[:500]}")


def main():
    args = parse_args()
    print("=== 即将设置的内容 ===")
    print("仓库:", REPO)
    print("About(%d 字符): %s" % (len(DESCRIPTION), DESCRIPTION))
    print("Topics(%d/20): %s" % (len(TOPICS), ", ".join(TOPICS)))

    if args.dry_run:
        print("\n[dry-run] 未发起任何写入。")
        return
    if not args.token:
        sys.exit("\n请先设置 GH_TOKEN 环境变量或用 --token 传入 PAT。")

    print("\n=== 写入 About ===")
    repo = call(args.token, "PATCH", "/repos/" + REPO, {
        "description": DESCRIPTION,
        "has_issues": True,
        "has_wiki": False,
    })
    print("description:", repo.get("description"))

    print("=== 写入 Topics ===")
    result = call(args.token, "PUT", "/repos/" + REPO + "/topics", {"names": TOPICS})
    print("topics:", result.get("names"))

    print("\n完成。仓库：https://github.com/" + REPO)


if __name__ == "__main__":
    main()
