# Agent Fleet Console —— LLM 预算管理与 Agent 舰队管理

> **自托管的 LLM 预算管理（LLM budget management）与 Agent 舰队管理（agent fleet management）一体化控制台**：追踪 Agent 成本、执行预算上限、路由模型、治理审批、审计每一次运行——一个开箱即用的可运行管理后台。

[English](README.md) · [功能](#-功能) · [快速开始](#-快速开始) · [架构](#-架构) · [路线图](#-路线图)

---

## 为什么做这个

把 AI Agent 跑在生产环境，会遇到两个没人用一个地方解决的问题：

1. **LLM 预算管理**——成本在模型、团队、任务之间失控。你需要预算计划、用量流水、成本记录和告警，在账单到来之前就掌控它。
2. **Agent 舰队管理**——Agent 散落在各种 harness 和仓库里。你需要一份舰队、成员、角色、能力的统一台账，配上任务分派、审批和审计轨迹。

大多数工具只做其中一半。**Agent Fleet Console 两个都做**，因为预算和舰队本质是同一个问题：*谁* 在 *哪个任务* 上花了 *多少钱*。它以 Spring Boot + Vue 管理后台交付，带真实演示数据，不是占位模板。

## ✨ 功能

**11 个业务域 / 39 个功能页面：**

| 业务域 | 页面数 | 核心内容 |
| --- | ---: | --- |
| 舰队管理 | 4 | 智能体舰队、成员、角色、能力声明 |
| 任务调度 | 5 | 任务看板、任务项、依赖、分派、检查点 |
| 预算成本 | 4 | 预算计划、流水、成本记录、成本告警 |
| 审批治理 | 4 | 审批流程、请求、步骤、决策 |
| 运行环境 | 4 | 运行会话、日志、执行轨迹、快照 |
| 模型路由 | 4 | 供应商、端点、路由规则、用量统计 |
| 工具注册 | 4 | 工具注册表、权限、调用、MCP 服务器 |
| 编排规则 | 3 | 工作流定义、节点、运行实例 |
| 团队协作 | 3 | 团队空间、成员、邀请 |
| 可观测性 | 2 | 运营指标日报、告警规则 |
| 审计合规 | 2 | 审计日志、合规检查 |

核心链路：舰队→任务→运行会话；预算→成本→告警；审批→决策；模型→路由→用量；工具→权限→调用。所有列表页支持筛选、分页、详情、新增、编辑、删除、导出。演示模式免登录，打开即自动签发会话。

## 📸 截图

![首页运营总览](docs/images/agentfleet-home.png)

![任务项列表](docs/images/agentfleet-af_task_item.png)

## 🚀 快速开始

```bash
# 1) 建库并导入结构与种子数据（MySQL 8）
mysql -uroot -proot -e "CREATE DATABASE IF NOT EXISTS agent_fleet_console DEFAULT CHARACTER SET utf8mb4"
cd agent_fleet_console-server
for f in db/init_tables.sql db/init_sys_user.sql db/init_menu.sql db/init_sys_flow.sql db/dict.sql db/init_seed.sql; do
  mysql -uroot -proot --default-character-set=utf8mb4 agent_fleet_console < "$f"
done

# 2) 启动后端（默认 :8142，可用 DB_URL / DB_USERNAME / DB_PASSWORD 覆盖）
mvn spring-boot:run

# 3) 启动前端（默认 :9042，代理 -> 127.0.0.1:8142）
cd ../agent_fleet_console-web
npm install
npm run dev
```

打开 <http://localhost:9042>。演示登录：`POST http://localhost:8142/auth/demo-login`。

## 🏗️ 架构

```
agent_fleet_console/
├── agent_fleet_console-web/     # Vue 3 + Vite 5 + Element Plus 前端
├── agent_fleet_console-server/  # Spring Boot 3.x + MyBatis-Plus 后端 + db/ 脚本
├── docs/
│   ├── images/                  # 截图
│   ├── design/                  # 策展表结构与功能设计
│   ├── database/                # 语义化演示数据 SQL
│   └── scripts/                 # 种子数据、菜单重建与生成脚本
└── README.md
```

- **后端**：Spring Boot 3.x（Java 21）+ MyBatis-Plus + MySQL 8 + POI 导出 + Knife4j/OpenAPI
- **前端**：Vue 3 + Vite 5 + Element Plus + Vue Router + Vuex + Axios
- **工程化**：码匠 codegen-server 四步向导 + 14 步流水线；SPEC 规格一致性护栏（39 表 341 字段，偏差率 >20% 阻断）
- **API**：统一 `code=200` 响应；演示模式免登录；`/{table}/page` 分页接口

## 📊 演示数据

39 张业务表、248 行真实语义数据：4 个舰队、11 个 Agent 员工、12 个研发/运营/数据任务，串起成本流水、审批决策、运行轨迹、模型用量与合规检查。

`docs/scripts/` 中的生成脚本含本机绝对路径常量，二次开发时请按需调整。

## 🗺️ 路线图

1. 真实任务执行器（分派到 Claude Code / Codex / Ollama 等 harness）
2. API Key 网关与按 Agent 的配额计量
3. 工作流 DAG 可视化编辑器
4. 成本预测与自动降本路由
5. 公开的 Agent/技能市场门户

## 🤝 贡献

欢迎 Issue 与 PR，开发环境和贡献流程见 [CONTRIBUTING.md](CONTRIBUTING.md)。

## 📄 许可

[MIT License](LICENSE)。

---

**关键词**：LLM 预算管理、Agent 舰队管理、LLM 成本治理、Agent 成本看板、AI Agent 管理、多智能体编排、自托管 Agent 后台、预算追踪、模型路由、工具注册、MCP Server、Agent 可观测性、管理后台、Spring Boot 3、Vue 3、MyBatis-Plus、代码生成、低代码、开发者工具。
