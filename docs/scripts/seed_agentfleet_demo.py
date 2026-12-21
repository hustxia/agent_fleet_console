# -*- coding: utf-8 -*-
"""用语义真实的演示数据替换 agent_fleet_console 业务表的随机种子数据。
用法: python seed_agentfleet_demo.py （生成 agentfleet_demo_seed.sql 并导入）
"""
import subprocess, os

MYSQL = r"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql.exe"
DB = "agent_fleet_console"
OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "agentfleet_demo_seed.sql")


def esc(v):
    if v is None:
        return "NULL"
    if isinstance(v, (int, float)):
        return str(v)
    s = str(v).replace("\\", "\\\\").replace("'", "''")
    return "'" + s + "'"


DATA = []

# ---- 舰队管理 ----
DATA.append(("agent_fleet",
    ["id", "fleet_code", "fleet_name", "owner", "description", "status", "agent_count", "budget_limit", "timezone", "established_at"], [
    (1, "FLT-001", "产品研发舰队", "陈昊", "负责需求分析、编码实现、代码审查与单测的全流程研发舰队", 1, 6, 50000.00, "Asia/Shanghai", "2026-01-08 09:00:00"),
    (2, "FLT-002", "内容运营舰队", "林悦", "负责选题策划、文案生成、多平台排版与发布的运营舰队", 1, 4, 20000.00, "Asia/Shanghai", "2026-02-15 10:30:00"),
    (3, "FLT-003", "数据洞察舰队", "周舟", "负责数据采集、SQL 分析、报表生成与异常归因的数据舰队", 1, 5, 30000.00, "Asia/Shanghai", "2026-03-02 14:00:00"),
    (4, "FLT-004", "客户支持舰队", "苏敏", "负责工单分类、自动回复与升级研判的支持舰队", 0, 3, 15000.00, "Asia/Shanghai", "2026-03-20 11:00:00"),
]))

DATA.append(("agent_role",
    ["id", "role_code", "role_name", "role_type", "responsibility", "permission_scope", "status", "priority"], [
    (1, "ROLE-PLAN", "规划者", "planning", "拆解目标、编排任务依赖、分配优先级", "task:*,workflow:read", 1, 1),
    (2, "ROLE-EXEC", "执行者", "execution", "执行具体任务：编码、检索、写作、分析", "task:execute,tool:invoke", 1, 2),
    (3, "ROLE-REVIEW", "审查者", "review", "审查产出质量、安全与合规性，给出修改意见", "task:review,audit:read", 1, 3),
    (4, "ROLE-OPS", "运维者", "operations", "监控运行状态、处理告警、保障可用性", "runtime:*,alert:*", 1, 4),
    (5, "ROLE-ANALYST", "分析师", "analysis", "分析成本、用量与绩效，输出优化建议", "metric:*,cost:read", 1, 5),
]))

DATA.append(("agent_member",
    ["id", "fleet_id", "agent_code", "agent_name", "agent_type", "role_id", "model_id", "status", "hourly_rate", "max_tokens", "last_active_at"], [
    (1, 1, "AGT-001", "架构规划师 Alpha", "planner", 1, 1, 1, 12.00, 128000, "2026-12-21 09:30:00"),
    (2, 1, "AGT-002", "编码工程师 Coder", "coder", 2, 2, 1, 8.50, 200000, "2026-12-21 10:12:00"),
    (3, 1, "AGT-003", "代码审查官 Reviewer", "reviewer", 3, 2, 1, 9.00, 128000, "2026-12-21 09:58:00"),
    (4, 1, "AGT-004", "测试工程师 Tester", "tester", 3, 3, 1, 6.50, 64000, "2026-12-20 17:40:00"),
    (5, 2, "AGT-005", "选题策划师 Scout", "researcher", 1, 1, 1, 7.00, 128000, "2026-12-21 08:45:00"),
    (6, 2, "AGT-006", "文案写手 Writer", "writer", 2, 2, 1, 5.50, 128000, "2026-12-21 10:05:00"),
    (7, 2, "AGT-007", "排版发布员 Publisher", "operator", 2, 3, 1, 4.00, 64000, "2026-12-20 16:20:00"),
    (8, 3, "AGT-008", "数据工程师 ETL", "analyst", 2, 1, 1, 9.50, 128000, "2026-12-21 09:15:00"),
    (9, 3, "AGT-009", "SQL 分析师 Query", "analyst", 2, 2, 1, 8.00, 200000, "2026-12-21 10:20:00"),
    (10, 3, "AGT-010", "洞察报告员 Insight", "analyst", 5, 2, 1, 7.50, 128000, "2026-12-20 18:00:00"),
    (11, 4, "AGT-011", "工单分类器 Triage", "operator", 2, 3, 0, 4.50, 64000, "2026-12-19 15:30:00"),
]))

DATA.append(("agent_capability",
    ["id", "member_id", "capability_code", "capability_name", "capability_type", "description", "level", "enabled"], [
    (1, 1, "CAP-ARCH", "系统架构设计", "planning", "根据需求输出模块划分、接口设计与技术选型", 5, 1),
    (2, 1, "CAP-TASK", "任务拆解", "planning", "将目标拆解为可执行的任务 DAG", 5, 1),
    (3, 2, "CAP-CODE", "Java 编码", "coding", "按需求与规范生成 Spring Boot 后端代码", 5, 1),
    (4, 2, "CAP-VUE", "Vue 前端编码", "coding", "生成 Vue 3 + Element Plus 页面", 4, 1),
    (5, 3, "CAP-REVIEW", "代码审查", "review", "按安全、性能、可读性维度审查代码", 5, 1),
    (6, 4, "CAP-TEST", "单元测试生成", "testing", "为业务代码生成 JUnit 测试用例", 4, 1),
    (7, 6, "CAP-WRITE", "长文写作", "writing", "生成结构化长文与多平台改写", 5, 1),
    (8, 9, "CAP-SQL", "SQL 生成", "analysis", "自然语言转只读 SQL 并解释结果", 5, 1),
    (9, 10, "CAP-CHART", "图表化结论", "analysis", "将数据结论转为图表建议与文字摘要", 4, 1),
]))

# ---- 模型路由 ----
DATA.append(("model_provider",
    ["id", "provider_code", "provider_name", "provider_type", "api_base", "status", "priority", "remark"], [
    (1, "PRV-ANTHROPIC", "Anthropic", "cloud", "https://api.anthropic.com/v1", 1, 1, "主供应商，编码任务优先"),
    (2, "PRV-OPENAI", "OpenAI", "cloud", "https://api.openai.com/v1", 1, 2, "通用任务与备份"),
    (3, "PRV-LOCAL", "本地 Ollama", "local", "http://127.0.0.1:11434/v1", 1, 3, "零遥测，敏感数据本地处理"),
    (4, "PRV-DEEPSEEK", "DeepSeek", "cloud", "https://api.deepseek.com/v1", 1, 4, "高性价比批量任务"),
]))

DATA.append(("model_endpoint",
    ["id", "provider_id", "endpoint_code", "model_name", "model_type", "context_window", "max_tokens", "price_input", "price_output", "status"], [
    (1, 1, "EP-CLAUDE-SONNET", "claude-sonnet-4", "chat", 200000, 32000, 3.0000, 15.0000, 1),
    (2, 1, "EP-CLAUDE-HAIKU", "claude-haiku-3.5", "chat", 200000, 8192, 0.8000, 4.0000, 1),
    (3, 2, "EP-GPT4O", "gpt-4o", "chat", 128000, 16384, 2.5000, 10.0000, 1),
    (4, 2, "EP-GPT4O-MINI", "gpt-4o-mini", "chat", 128000, 16384, 0.1500, 0.6000, 1),
    (5, 3, "EP-QWEN-LOCAL", "qwen2.5-coder:7b", "chat", 32000, 8192, 0.0000, 0.0000, 1),
    (6, 4, "EP-DEEPSEEK-V3", "deepseek-chat", "chat", 64000, 8192, 0.2700, 1.1000, 1),
]))

DATA.append(("model_route",
    ["id", "route_code", "route_name", "match_type", "match_value", "primary_endpoint", "fallback_endpoint", "strategy", "status", "priority"], [
    (1, "RT-CODE", "编码任务路由", "task_type", "coding", 1, 5, "cost_aware", 1, 1),
    (2, "RT-REVIEW", "审查任务路由", "task_type", "review", 1, 3, "quality_first", 1, 2),
    (3, "RT-WRITE", "写作任务路由", "task_type", "writing", 3, 4, "balanced", 1, 3),
    (4, "RT-SENSITIVE", "敏感数据路由", "label", "sensitive", 5, 5, "local_only", 1, 0),
    (5, "RT-BATCH", "批量任务路由", "task_type", "batch", 6, 4, "cheapest", 1, 4),
]))

DATA.append(("model_usage",
    ["id", "endpoint_id", "member_id", "request_count", "input_tokens", "output_tokens", "total_cost", "stat_date"], [
    (1, 1, 2, 142, 568000, 142000, 142.00, "2026-12-19"),
    (2, 1, 3, 88, 352000, 88000, 88.00, "2026-12-19"),
    (3, 2, 6, 210, 420000, 105000, 33.60, "2026-12-19"),
    (4, 3, 9, 156, 624000, 156000, 39.00, "2026-12-19"),
    (5, 5, 2, 320, 640000, 160000, 0.00, "2026-12-20"),
    (6, 6, 8, 480, 960000, 240000, 25.92, "2026-12-20"),
    (7, 1, 1, 64, 256000, 64000, 64.00, "2026-12-20"),
    (8, 4, 7, 520, 520000, 130000, 7.80, "2026-12-21"),
]))

# ---- 舰队任务看板 ----
DATA.append(("task_board",
    ["id", "board_code", "board_name", "fleet_id", "description", "status", "task_count", "owner"], [
    (1, "BD-001", "V9.5 版本研发", 1, "代码生成器 V9.5 版本的需求、开发、测试与发布任务", 1, 8, "陈昊"),
    (2, "BD-002", "12 月内容排期", 2, "公众号、知乎、小红书多平台内容生产排期", 1, 6, "林悦"),
    (3, "BD-003", "经营日报体系", 3, "搭建每日经营指标采集、SQL 分析与报表生成链路", 1, 5, "周舟"),
    (4, "BD-004", "工单智能分流", 4, "客服工单自动分类、优先级研判与升级提醒", 0, 3, "苏敏"),
]))

DATA.append(("af_task_item",
    ["id", "board_id", "task_code", "title", "description", "task_type", "priority", "status", "assignee_id", "progress", "estimate_hours", "actual_hours", "due_at", "completed_at"], [
    (1, 1, "TK-1001", "设计 SPEC 规格一致性护栏", "为流水线增加 CONFIRMED SPEC 校验与偏差率对账，偏差超过 20% 阻断 converge", "coding", 1, 3, 2, 100, 6.0, 5.5, "2026-12-10 18:00:00", "2026-12-10 17:20:00"),
    (2, 1, "TK-1002", "实现端口冲突自动探测", "allocatePort 从 base 起探测可绑定端口，避开 draft/running 流水线", "coding", 1, 3, 2, 100, 4.0, 4.2, "2026-12-12 18:00:00", "2026-12-12 16:50:00"),
    (3, 1, "TK-1003", "审查 SPEC 对账代码", "审查 parseExpectation 与偏差计算逻辑，检查边界与空指针", "review", 2, 3, 3, 100, 2.0, 1.8, "2026-12-13 12:00:00", "2026-12-13 11:30:00"),
    (4, 1, "TK-1004", "补充规格一致性单元测试", "覆盖字段缺失、枚举多余、偏差率边界等场景", "testing", 2, 3, 4, 80, 3.0, 2.4, "2026-12-21 18:00:00", None),
    (5, 1, "TK-1005", "编写 V9.5 发布说明", "整理新特性、破坏性变更与升级指引", "writing", 3, 2, 6, 40, 2.5, 1.0, "2026-12-22 18:00:00", None),
    (6, 1, "TK-1006", "生成物首页运营总览重构", "替换占位文案为 KPI、趋势图与热门排行", "coding", 2, 2, 2, 60, 3.0, 1.8, "2026-12-22 12:00:00", None),
    (7, 2, "TK-2001", "撰写 Agent 编排趋势解读", "基于 GitHub Trending 数据写深度解读文章", "writing", 1, 3, 6, 100, 4.0, 3.6, "2026-12-18 18:00:00", "2026-12-18 17:10:00"),
    (8, 2, "TK-2002", "多平台排版与发布", "将文章排版为公众号、知乎、小红书三个版本并推送草稿箱", "operation", 2, 2, 7, 50, 2.0, 1.0, "2026-12-21 18:00:00", None),
    (9, 3, "TK-3001", "采集近 30 天经营数据", "从业务库抽取订单、成本、调用量数据到分析库", "analysis", 1, 3, 8, 100, 3.0, 2.8, "2026-12-19 18:00:00", "2026-12-19 17:30:00"),
    (10, 3, "TK-3002", "生成经营分析 SQL", "按指标口径编写只读 SQL 并产出日报数据集", "analysis", 2, 2, 9, 70, 4.0, 2.8, "2026-12-21 18:00:00", None),
    (11, 3, "TK-3003", "输出成本异常归因报告", "定位成本突增的模型与任务，给出优化建议", "analysis", 3, 1, 10, 20, 2.0, 0.4, "2026-12-22 12:00:00", None),
    (12, 4, "TK-4001", "工单分类规则梳理", "整理历史工单，定义分类标签与优先级规则", "analysis", 2, 1, 11, 30, 5.0, 1.5, "2026-12-23 18:00:00", None),
]))

DATA.append(("task_dependency",
    ["id", "task_id", "depends_on_id", "dep_type", "status"], [
    (1, 4, 3, "finish_to_start", 1),
    (2, 5, 4, "finish_to_start", 1),
    (3, 6, 1, "finish_to_start", 1),
    (4, 8, 7, "finish_to_start", 1),
    (5, 10, 9, "finish_to_start", 1),
    (6, 11, 10, "finish_to_start", 1),
]))

DATA.append(("task_assignment",
    ["id", "task_id", "member_id", "assign_type", "status", "assigned_at", "accept_at"], [
    (1, 1, 2, "auto", 1, "2026-12-08 09:00:00", "2026-12-08 09:02:00"),
    (2, 2, 2, "auto", 1, "2026-12-10 09:00:00", "2026-12-10 09:01:00"),
    (3, 3, 3, "manual", 1, "2026-12-13 09:00:00", "2026-12-13 09:03:00"),
    (4, 4, 4, "auto", 1, "2026-12-14 09:00:00", "2026-12-14 09:05:00"),
    (5, 5, 6, "manual", 1, "2026-12-18 09:00:00", "2026-12-18 09:01:00"),
    (6, 7, 6, "auto", 1, "2026-12-16 09:00:00", "2026-12-16 09:02:00"),
    (7, 8, 7, "auto", 1, "2026-12-18 18:00:00", "2026-12-18 18:04:00"),
    (8, 9, 8, "auto", 1, "2026-12-18 09:00:00", "2026-12-18 09:01:00"),
    (9, 10, 9, "auto", 1, "2026-12-19 18:00:00", "2026-12-19 18:02:00"),
    (10, 11, 10, "manual", 1, "2026-12-21 09:00:00", "2026-12-21 09:03:00"),
]))

DATA.append(("task_checkpoint",
    ["id", "task_id", "checkpoint_name", "checkpoint_type", "status", "result", "checked_at"], [
    (1, 1, "技术方案评审", "review", 3, "方案通过，进入编码阶段", "2026-12-08 15:00:00"),
    (2, 1, "单元测试覆盖率检查", "quality", 3, "覆盖率 82%，达标", "2026-12-10 16:30:00"),
    (3, 2, "并发安全审查", "review", 3, "synchronized + DB 查重双重防线确认", "2026-12-11 14:00:00"),
    (4, 3, "代码审查通过", "review", 3, "无高危问题，2 条建议已采纳", "2026-12-13 11:20:00"),
    (5, 4, "测试用例评审", "quality", 2, "待补充边界用例", "2026-12-20 10:00:00"),
    (6, 7, "事实核查", "quality", 3, "数据来源已交叉验证", "2026-12-18 16:00:00"),
    (7, 10, "SQL 只读校验", "security", 2, "复核中", "2026-12-21 10:00:00"),
]))

# ---- 预算成本 ----
DATA.append(("budget_plan",
    ["id", "plan_code", "plan_name", "fleet_id", "period_type", "total_amount", "used_amount", "currency", "status", "start_date", "end_date"], [
    (1, "BP-2026-12-01", "研发舰队 12 月预算", 1, "monthly", 50000.00, 28450.00, "CNY", 1, "2026-12-01", "2026-12-31"),
    (2, "BP-2026-12-02", "运营舰队 12 月预算", 2, "monthly", 20000.00, 8320.00, "CNY", 1, "2026-12-01", "2026-12-31"),
    (3, "BP-2026-12-03", "数据舰队 12 月预算", 3, "monthly", 30000.00, 12460.00, "CNY", 1, "2026-12-01", "2026-12-31"),
    (4, "BP-2026-Q4-04", "客户支持 Q4 预算", 4, "quarterly", 15000.00, 15200.00, "CNY", 1, "2026-10-01", "2026-12-31"),
]))

DATA.append(("budget_ledger",
    ["id", "plan_id", "txn_type", "txn_no", "amount", "balance_after", "member_id", "task_id", "remark", "txn_at"], [
    (1, 1, "allocate", "TXN-00001", 50000.00, 50000.00, None, None, "12 月预算下发", "2026-12-01 00:00:00"),
    (2, 1, "consume", "TXN-00002", 142.00, 49858.00, 2, 1, "编码任务模型调用", "2026-12-10 17:00:00"),
    (3, 1, "consume", "TXN-00003", 88.00, 49770.00, 3, 3, "审查任务模型调用", "2026-12-13 11:00:00"),
    (4, 1, "consume", "TXN-00004", 210.00, 49560.00, 2, 6, "前端页面生成", "2026-12-20 16:00:00"),
    (5, 2, "allocate", "TXN-00005", 20000.00, 20000.00, None, None, "12 月预算下发", "2026-12-01 00:00:00"),
    (6, 2, "consume", "TXN-00006", 33.60, 19966.40, 6, 7, "文章生成", "2026-12-18 16:00:00"),
    (7, 3, "allocate", "TXN-00007", 30000.00, 30000.00, None, None, "12 月预算下发", "2026-12-01 00:00:00"),
    (8, 3, "consume", "TXN-00008", 39.00, 29961.00, 9, 10, "经营分析 SQL", "2026-12-20 10:00:00"),
    (9, 4, "allocate", "TXN-00009", 15000.00, 15000.00, None, None, "Q4 预算下发", "2026-10-01 00:00:00"),
    (10, 4, "consume", "TXN-00010", 15200.00, -200.00, 11, 12, "工单分类批次调用", "2026-12-20 18:00:00"),
]))

DATA.append(("cost_record",
    ["id", "member_id", "task_id", "model_id", "cost_type", "input_tokens", "output_tokens", "unit_price", "amount", "cost_at"], [
    (1, 2, 1, 1, "model_call", 568000, 142000, 3.0000, 142.00, "2026-12-10 17:00:00"),
    (2, 3, 3, 1, "model_call", 352000, 88000, 3.0000, 88.00, "2026-12-13 11:00:00"),
    (3, 2, 6, 1, "model_call", 840000, 210000, 3.0000, 210.00, "2026-12-20 16:00:00"),
    (4, 6, 7, 2, "model_call", 420000, 105000, 0.8000, 33.60, "2026-12-18 16:00:00"),
    (5, 9, 10, 3, "model_call", 624000, 156000, 2.5000, 39.00, "2026-12-20 10:00:00"),
    (6, 8, 9, 6, "model_call", 960000, 240000, 0.2700, 25.92, "2026-12-19 17:00:00"),
    (7, 1, 2, 1, "model_call", 256000, 64000, 3.0000, 64.00, "2026-12-12 16:00:00"),
    (8, 11, 12, 4, "model_call", 520000, 130000, 0.1500, 7.80, "2026-12-20 18:00:00"),
]))

DATA.append(("cost_alert",
    ["id", "plan_id", "alert_type", "threshold", "current_value", "alert_level", "status", "triggered_at"], [
    (1, 1, "budget_80pct", 40000.00, 28450.00, "warning", 1, "2026-12-20 10:00:00"),
    (2, 2, "budget_50pct", 10000.00, 8320.00, "info", 1, "2026-12-19 10:00:00"),
    (3, 3, "daily_cost_spike", 1000.00, 1246.00, "warning", 1, "2026-12-20 12:00:00"),
    (4, 4, "budget_exceeded", 15000.00, 15200.00, "critical", 1, "2026-12-20 18:05:00"),
]))

# ---- 审批治理 ----
DATA.append(("approval_flow",
    ["id", "flow_code", "flow_name", "flow_type", "description", "status", "node_count"], [
    (1, "AF-COST", "大额成本支出审批", "cost", "单笔超过 5000 元的模型调用或资源采购需审批", 1, 3),
    (2, "AF-MODEL", "新模型接入审批", "compliance", "接入新模型供应商前的安全与合规评估", 1, 2),
    (3, "AF-TOOL", "高危工具授权审批", "security", "授予高危工具调用权限时的审批流程", 1, 2),
]))

DATA.append(("approval_request",
    ["id", "request_no", "flow_id", "title", "applicant", "amount", "status", "current_node", "submitted_at", "finished_at"], [
    (1, "REQ-2026-0121", 1, "Q4 工单分类批量调用追加预算", "苏敏", 5000.00, 2, "部门负责人审批", "2026-12-20 18:10:00", None),
    (2, "REQ-2026-0118", 2, "接入 DeepSeek 模型端点", "陈昊", 0.00, 3, "已完成", "2026-12-18 09:00:00", "2026-12-18 15:30:00"),
    (3, "REQ-2026-0115", 3, "授予浏览器自动化工具权限", "林悦", 0.00, 3, "已完成", "2026-12-15 10:00:00", "2026-12-15 14:00:00"),
    (4, "REQ-2026-0120", 1, "研发舰队追加 12 月预算", "陈昊", 8000.00, 2, "财务审批", "2026-12-19 11:00:00", None),
]))

DATA.append(("approval_step",
    ["id", "request_id", "step_no", "step_name", "approver", "action", "comment", "status", "acted_at"], [
    (1, 1, 1, "舰队负责人审批", "苏敏", "submit", "工单量激增，需追加预算", 3, "2026-12-20 18:10:00"),
    (2, 1, 2, "部门负责人审批", "陈昊", "pending", None, 2, None),
    (3, 1, 3, "财务审批", "财务组", "pending", None, 0, None),
    (4, 2, 1, "安全评估", "安全组", "approve", "模型端点符合安全要求", 3, "2026-12-18 11:00:00"),
    (5, 2, 2, "架构审批", "陈昊", "approve", "同意接入", 3, "2026-12-18 15:30:00"),
    (6, 3, 1, "安全评估", "安全组", "approve", "工具权限范围可控", 3, "2026-12-15 12:00:00"),
    (7, 3, 2, "负责人审批", "陈昊", "approve", "同意授权", 3, "2026-12-15 14:00:00"),
    (8, 4, 1, "舰队负责人审批", "陈昊", "submit", "版本研发需追加预算", 3, "2026-12-19 11:00:00"),
    (9, 4, 2, "部门负责人审批", "陈昊", "approve", "同意追加", 3, "2026-12-19 14:00:00"),
    (10, 4, 3, "财务审批", "财务组", "pending", None, 2, None),
]))

DATA.append(("approval_decision",
    ["id", "request_id", "step_id", "decision", "reason", "decided_by", "decided_at"], [
    (1, 2, 5, "approved", "通过接入", "陈昊", "2026-12-18 15:30:00"),
    (2, 3, 7, "approved", "通过授权", "陈昊", "2026-12-15 14:00:00"),
    (3, 4, 9, "approved", "部门层面同意", "陈昊", "2026-12-19 14:00:00"),
]))

# ---- 运行环境 ----
DATA.append(("run_session",
    ["id", "session_no", "member_id", "task_id", "runtime_type", "status", "start_at", "end_at", "duration_sec", "error_count"], [
    (1, "SES-20261210-001", 2, 1, "sandbox", 3, "2026-12-10 14:00:00", "2026-12-10 17:20:00", 12000, 0),
    (2, "SES-20261212-002", 2, 2, "sandbox", 3, "2026-12-12 14:00:00", "2026-12-12 16:50:00", 10200, 1),
    (3, "SES-20261213-003", 3, 3, "sandbox", 3, "2026-12-13 10:00:00", "2026-12-13 11:30:00", 5400, 0),
    (4, "SES-20261220-004", 2, 6, "sandbox", 2, "2026-12-21 09:00:00", None, 3600, 0),
    (5, "SES-20261218-005", 6, 7, "hosted", 3, "2026-12-18 15:00:00", "2026-12-18 17:10:00", 7800, 0),
    (6, "SES-20261220-006", 9, 10, "sandbox", 1, "2026-12-21 10:00:00", None, 1800, 2),
    (7, "SES-20261219-007", 8, 9, "hosted", 3, "2026-12-19 15:00:00", "2026-12-19 17:30:00", 9000, 0),
]))

DATA.append(("run_log",
    ["id", "session_id", "log_level", "log_type", "message", "source", "logged_at"], [
    (1, 1, "INFO", "start", "会话启动，加载上下文 128KB", "runtime", "2026-12-10 14:00:05"),
    (2, 1, "INFO", "model_call", "调用 claude-sonnet-4 生成规格对账代码", "model-router", "2026-12-10 14:05:00"),
    (3, 1, "INFO", "tool_call", "执行文件写入 spec-guard.java", "tool-registry", "2026-12-10 14:30:00"),
    (4, 1, "INFO", "finish", "任务完成，产出 3 个文件", "runtime", "2026-12-10 17:20:00"),
    (5, 2, "WARN", "retry", "端口 8141 被占用，自动顺延到 8142", "allocator", "2026-12-12 14:20:00"),
    (6, 2, "INFO", "finish", "任务完成，1 次重试", "runtime", "2026-12-12 16:50:00"),
    (7, 3, "INFO", "review", "审查完成，无高危问题", "reviewer", "2026-12-13 11:30:00"),
    (8, 6, "ERROR", "model_call", "模型返回超时，第 2 次重试", "model-router", "2026-12-21 10:15:00"),
    (9, 6, "WARN", "budget", "当前任务成本接近单任务上限", "budget-guard", "2026-12-21 10:20:00"),
]))

DATA.append(("run_trace",
    ["id", "session_id", "trace_no", "span_name", "span_type", "parent_span", "duration_ms", "status", "started_at"], [
    (1, 1, "TR-001", "load_context", "internal", None, 1200, 3, "2026-12-10 14:00:05"),
    (2, 1, "TR-002", "model_call_1", "llm", "TR-001", 185000, 3, "2026-12-10 14:02:00"),
    (3, 1, "TR-003", "write_file", "tool", "TR-002", 800, 3, "2026-12-10 14:30:00"),
    (4, 1, "TR-004", "model_call_2", "llm", "TR-001", 220000, 3, "2026-12-10 15:00:00"),
    (5, 2, "TR-005", "port_probe", "tool", None, 300, 3, "2026-12-12 14:20:00"),
    (6, 6, "TR-006", "model_call_timeout", "llm", None, 30000, 4, "2026-12-21 10:15:00"),
    (7, 6, "TR-007", "model_call_retry", "llm", "TR-006", 28000, 1, "2026-12-21 10:16:00"),
]))

DATA.append(("run_snapshot",
    ["id", "session_id", "snapshot_name", "snapshot_type", "content", "size_bytes", "created_at"], [
    (1, 1, "规格对账实现 v1", "code", "GenConvergeServiceImpl.parseExpectation 完整实现，含字段清单与枚举对账", 18432, "2026-12-10 17:00:00"),
    (2, 1, "任务上下文", "context", "SPEC 规格、39 表设计、初始提示词与约束条件", 65536, "2026-12-10 14:00:00"),
    (3, 3, "审查报告", "report", "代码审查结果：0 高危、2 建议、覆盖率 82%", 8192, "2026-12-13 11:25:00"),
    (4, 5, "文章草稿", "artifact", "Agent 编排趋势解读文章 Markdown 草稿", 24576, "2026-12-18 17:00:00"),
    (5, 7, "经营数据集", "data", "近 30 天订单、成本、调用量聚合结果", 126976, "2026-12-19 17:25:00"),
]))

# ---- 工具注册 ----
DATA.append(("tool_registry",
    ["id", "tool_code", "tool_name", "tool_type", "description", "endpoint", "auth_type", "status", "version", "owner"], [
    (1, "TL-CODE", "代码读写工具", "filesystem", "读写工作区文件，支持创建、编辑、删除", "local://workspace", "rbac", 1, "2.1.0", "平台组"),
    (2, "TL-SHELL", "命令执行工具", "shell", "在沙箱中执行受控命令", "local://sandbox", "rbac", 1, "1.8.0", "平台组"),
    (3, "TL-WEB", "联网搜索工具", "web", "聚合多引擎搜索并返回带引用摘要", "https://api.search.internal/v1", "apikey", 1, "3.0.2", "检索组"),
    (4, "TL-BROWSER", "浏览器自动化", "browser", "Playwright 无头浏览器操作", "local://playwright", "rbac", 1, "1.4.0", "自动化组"),
    (5, "TL-SQL", "只读 SQL 查询", "database", "在受控连接执行只读 SQL", "jdbc://analytics-ro", "rbac", 1, "2.0.1", "数据平台组"),
    (6, "TL-PUBLISH", "内容发布工具", "api", "推送内容到公众号、知乎等平台草稿箱", "https://api.publish.internal/v1", "apikey", 1, "1.6.0", "内容组"),
]))

DATA.append(("tool_permission",
    ["id", "tool_id", "role_id", "member_id", "permission_type", "status", "granted_at"], [
    (1, 1, 2, None, "read_write", 1, "2026-01-08 09:00:00"),
    (2, 2, 2, None, "execute", 1, "2026-01-08 09:00:00"),
    (3, 3, 1, None, "read", 1, "2026-02-15 10:00:00"),
    (4, 4, 2, 7, "execute", 1, "2026-03-01 10:00:00"),
    (5, 5, 5, 9, "read", 1, "2026-03-02 14:00:00"),
    (6, 6, 2, 6, "execute", 1, "2026-03-15 10:00:00"),
]))

DATA.append(("tool_invocation",
    ["id", "tool_id", "member_id", "task_id", "session_id", "params", "result_status", "duration_ms", "invoked_at"], [
    (1, 1, 2, 1, 1, "{\"action\":\"write\",\"path\":\"spec-guard.java\"}", 3, 800, "2026-12-10 14:30:00"),
    (2, 2, 2, 2, 2, "{\"cmd\":\"mvn compile\"}", 3, 45000, "2026-12-12 15:00:00"),
    (3, 3, 6, 7, 5, "{\"query\":\"AI Agent 编排 2026\",\"top_k\":10}", 3, 2300, "2026-12-18 15:10:00"),
    (4, 5, 9, 10, 6, "{\"sql\":\"SELECT date, cost FROM daily_metrics\"}", 3, 1500, "2026-12-21 10:05:00"),
    (5, 6, 7, 8, 5, "{\"platform\":\"wechat\",\"title\":\"Agent 编排趋势\"}", 3, 3200, "2026-12-18 17:00:00"),
    (6, 4, 7, 8, 5, "{\"url\":\"https://example.com\",\"action\":\"screenshot\"}", 4, 10000, "2026-12-18 16:40:00"),
]))

DATA.append(("mcp_server",
    ["id", "server_code", "server_name", "server_url", "transport_type", "tool_count", "status", "health_status", "last_check_at"], [
    (1, "MCP-GITHUB", "GitHub MCP", "https://mcp.github.example.com", "sse", 12, 1, "healthy", "2026-12-21 10:30:00"),
    (2, "MCP-FS", "文件系统 MCP", "local://mcp-filesystem", "stdio", 8, 1, "healthy", "2026-12-21 10:30:00"),
    (3, "MCP-DB", "数据库 MCP", "jdbc://mcp-analytics", "stdio", 5, 1, "healthy", "2026-12-21 10:29:00"),
    (4, "MCP-BROWSER", "浏览器 MCP", "local://mcp-playwright", "stdio", 6, 1, "degraded", "2026-12-21 10:28:00"),
    (5, "MCP-PUBLISH", "发布 MCP", "https://mcp.publish.example.com", "sse", 4, 0, "down", "2026-12-20 18:00:00"),
]))

# ---- 编排规则 ----
DATA.append(("workflow_definition",
    ["id", "flow_code", "flow_name", "fleet_id", "description", "status", "node_count", "version"], [
    (1, "WF-CODE", "标准研发流水线", 1, "需求→编码→审查→测试→发布的完整研发流程", 1, 5, "1.4.0"),
    (2, "WF-CONTENT", "内容生产流水线", 2, "选题→写作→事实核查→排版→发布", 1, 5, "1.2.0"),
    (3, "WF-DAILY", "经营日报流水线", 3, "采集→SQL 分析→报告生成→异常归因", 1, 4, "1.1.0"),
    (4, "WF-TRIAGE", "工单分流流水线", 4, "分类→优先级研判→自动回复→升级", 0, 3, "0.9.0"),
]))

DATA.append(("workflow_node",
    ["id", "flow_id", "node_code", "node_name", "node_type", "member_id", "config_json", "status", "sort_order"], [
    (1, 1, "ND-101", "需求分析", "planning", 1, "{\"output\":\"task_dag\"}", 1, 1),
    (2, 1, "ND-102", "编码实现", "coding", 2, "{\"max_rounds\":5}", 1, 2),
    (3, 1, "ND-103", "代码审查", "review", 3, "{\"block_on_high\":true}", 1, 3),
    (4, 1, "ND-104", "单元测试", "testing", 4, "{\"min_coverage\":80}", 1, 4),
    (5, 1, "ND-105", "发布", "deploy", 2, "{\"require_approval\":true}", 1, 5),
    (6, 2, "ND-201", "选题策划", "planning", 5, "{}", 1, 1),
    (7, 2, "ND-202", "文案写作", "writing", 6, "{\"tone\":\"professional\"}", 1, 2),
    (8, 2, "ND-203", "事实核查", "review", 5, "{}", 1, 3),
    (9, 3, "ND-301", "数据采集", "etl", 8, "{\"window\":\"30d\"}", 1, 1),
    (10, 3, "ND-302", "SQL 分析", "analysis", 9, "{\"readonly\":true}", 1, 2),
    (11, 3, "ND-303", "报告生成", "writing", 10, "{}", 1, 3),
]))

DATA.append(("workflow_run",
    ["id", "flow_id", "run_no", "status", "trigger_type", "start_at", "end_at", "duration_sec", "error_message"], [
    (1, 1, "RUN-20261208-001", 3, "manual", "2026-12-08 09:00:00", "2026-12-10 17:20:00", 121200, None),
    (2, 1, "RUN-20261212-002", 3, "manual", "2026-12-12 09:00:00", "2026-12-12 16:50:00", 28200, None),
    (3, 1, "RUN-20261220-003", 2, "webhook", "2026-12-21 09:00:00", None, 3600, None),
    (4, 2, "RUN-20261216-004", 3, "schedule", "2026-12-16 15:00:00", "2026-12-16 17:10:00", 7800, None),
    (5, 2, "RUN-20261218-005", 3, "manual", "2026-12-18 15:00:00", "2026-12-18 17:10:00", 7800, None),
    (6, 3, "RUN-20261219-006", 3, "schedule", "2026-12-19 15:00:00", "2026-12-19 17:30:00", 9000, None),
    (7, 3, "RUN-20261220-007", 2, "schedule", "2026-12-21 10:00:00", None, 1800, None),
]))

# ---- 团队协作 ----
DATA.append(("team_space",
    ["id", "space_code", "space_name", "owner", "description", "status", "member_count", "quota_limit"], [
    (1, "SP-001", "产品研发中心", "陈昊", "跨舰队研发协作空间", 1, 8, 100000.00),
    (2, "SP-002", "内容中台", "林悦", "内容生产与发布协作空间", 1, 5, 40000.00),
    (3, "SP-003", "数据智能部", "周舟", "数据分析与洞察协作空间", 1, 6, 60000.00),
]))

DATA.append(("team_member",
    ["id", "space_id", "user_name", "user_type", "role", "status", "joined_at", "last_login_at"], [
    (1, 1, "陈昊", "human", "owner", 1, "2026-01-08 09:00:00", "2026-12-21 10:30:00"),
    (2, 1, "陈昊", "agent", "member", 1, "2026-01-08 09:00:00", "2026-12-21 09:30:00"),
    (3, 1, "编码工程师 Coder", "agent", "member", 1, "2026-01-10 09:00:00", "2026-12-21 10:12:00"),
    (4, 1, "代码审查官 Reviewer", "agent", "member", 1, "2026-01-10 09:00:00", "2026-12-21 09:58:00"),
    (5, 2, "林悦", "human", "owner", 1, "2026-02-15 10:00:00", "2026-12-21 09:00:00"),
    (6, 2, "文案写手 Writer", "agent", "member", 1, "2026-02-20 10:00:00", "2026-12-21 10:05:00"),
    (7, 3, "周舟", "human", "owner", 1, "2026-03-02 14:00:00", "2026-12-21 08:50:00"),
    (8, 3, "SQL 分析师 Query", "agent", "member", 1, "2026-03-05 14:00:00", "2026-12-21 10:20:00"),
]))

DATA.append(("team_invitation",
    ["id", "space_id", "invite_code", "email", "role", "status", "expire_at", "invited_at"], [
    (1, 1, "INV-A1B2C3", "dev@example.com", "member", 1, "2026-12-31 23:59:59", "2026-12-20 10:00:00"),
    (2, 1, "INV-D4E5F6", "qa@example.com", "viewer", 1, "2026-12-31 23:59:59", "2026-12-20 11:00:00"),
    (3, 2, "INV-G7H8I9", "content@example.com", "member", 1, "2026-12-28 23:59:59", "2026-12-19 14:00:00"),
    (4, 3, "INV-J1K2L3", "bi@example.com", "member", 0, "2026-12-18 23:59:59", "2026-12-15 09:00:00"),
]))

# ---- 可观测性 ----
DATA.append(("af_metric_daily",
    ["id", "stat_date", "active_agents", "task_created", "task_completed", "total_cost", "call_count", "success_rate", "avg_duration"], [
    (1, "2026-12-15", 7, 18, 15, 286.50, 420, 96.50, 1420),
    (2, "2026-12-16", 8, 22, 20, 312.80, 486, 97.20, 1350),
    (3, "2026-12-17", 8, 20, 19, 298.40, 455, 96.80, 1380),
    (4, "2026-12-18", 9, 26, 24, 368.20, 520, 98.10, 1290),
    (5, "2026-12-19", 9, 24, 22, 342.60, 498, 97.60, 1320),
    (6, "2026-12-20", 10, 30, 26, 412.30, 586, 95.80, 1450),
    (7, "2026-12-21", 8, 16, 12, 268.90, 380, 96.20, 1390),
]))

DATA.append(("af_alert_rule",
    ["id", "rule_code", "rule_name", "metric_type", "operator", "threshold", "alert_level", "status", "channel"], [
    (1, "AR-001", "预算使用率超 80%", "budget_usage", ">=", 80.00, "warning", 1, "飞书/研发负责人"),
    (2, "AR-002", "单日成本突增", "daily_cost", ">=", 1000.00, "critical", 1, "飞书/财务"),
    (3, "AR-003", "任务成功率低于 95%", "success_rate", "<=", 95.00, "warning", 1, "邮件/运维"),
    (4, "AR-004", "MCP 服务不可用", "mcp_health", "==", 0.00, "critical", 1, "短信/运维"),
    (5, "AR-005", "平均耗时超阈值", "avg_duration", ">=", 3000.00, "info", 1, "飞书/架构组"),
]))

# ---- 审计合规 ----
DATA.append(("audit_log",
    ["id", "log_type", "operator", "target_type", "target_id", "action", "detail", "ip", "status", "operated_at"], [
    (1, "approval", "陈昊", "approval_request", 2, "approve", "审批通过 DeepSeek 模型接入", "10.0.12.34", 1, "2026-12-18 15:30:00"),
    (2, "budget", "苏敏", "approval_request", 1, "submit", "提交追加预算申请", "10.0.12.56", 1, "2026-12-20 18:10:00"),
    (3, "tool", "林悦", "tool_permission", 6, "grant", "授予内容发布工具权限", "10.0.13.21", 1, "2026-03-15 10:00:00"),
    (4, "model", "陈昊", "model_endpoint", 6, "create", "创建 DeepSeek 模型端点", "10.0.12.34", 1, "2026-12-18 14:00:00"),
    (5, "task", "系统", "task_item", 4, "assign", "自动分派任务给测试工程师", "127.0.0.1", 1, "2026-12-14 09:00:00"),
    (6, "security", "安全组", "mcp_server", 5, "disable", "发布 MCP 健康检查失败，已停用", "10.0.14.10", 1, "2026-12-20 18:00:00"),
]))

DATA.append(("compliance_check",
    ["id", "check_code", "check_name", "check_type", "target_type", "status", "risk_level", "finding", "checked_at"], [
    (1, "CC-001", "模型供应商合规评估", "vendor", "model_provider", 3, "low", "全部供应商符合数据处理协议", "2026-12-18 14:30:00"),
    (2, "CC-002", "敏感数据本地化检查", "data", "model_route", 3, "low", "敏感标签任务已强制走本地模型", "2026-12-20 10:00:00"),
    (3, "CC-003", "高危工具权限审计", "permission", "tool_permission", 2, "medium", "1 项工具权限到期未复核", "2026-12-21 09:00:00"),
    (4, "CC-004", "预算超支合规检查", "finance", "budget_plan", 4, "high", "客户支持舰队 Q4 预算超支 200 元", "2026-12-20 18:10:00"),
    (5, "CC-005", "审计日志完整性", "audit", "audit_log", 3, "low", "日志连续无缺失", "2026-12-21 08:00:00"),
]))


def build():
    lines = ["-- 由 seed_agentfleet_demo.py 生成：语义真实化的演示数据", "SET NAMES utf8mb4;", f"USE `{DB}`;", "SET FOREIGN_KEY_CHECKS = 0;"]
    for table, cols, rows in DATA:
        lines.append(f"TRUNCATE TABLE `{table}`;")
    for table, cols, rows in DATA:
        allcols = list(cols)
        chunks = []
        for r in rows:
            sql = f"INSERT INTO `{table}` ({', '.join('`'+c+'`' for c in allcols)}) VALUES ({', '.join(esc(v) for v in r)});"
            chunks.append(sql)
        lines.extend(chunks)
    lines.append("SET FOREIGN_KEY_CHECKS = 1;")
    return "\n".join(lines) + "\n"


def main():
    sql_text = build()
    with open(OUT, "w", encoding="utf-8") as f:
        f.write(sql_text)
    p = subprocess.run([MYSQL, "-uroot", "-proot", "--default-character-set=utf8mb4", DB],
                       stdin=open(OUT, "rb"), capture_output=True)
    err = p.stderr.decode("utf-8", "replace")
    if p.returncode != 0:
        print("IMPORT FAILED:", err[:2000])
        raise SystemExit(1)
    print("OK ->", OUT, "tables:", len(DATA), "rows:", sum(len(r) for _, _, r in DATA))
    for t, c, r in DATA:
        print(f"  {t:22s} {len(r)} rows")


if __name__ == "__main__":
    main()
