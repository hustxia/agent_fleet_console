/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 按 11 个业务域重建（数据源：agentfleet_tables.json 设计 + gen_table 表注释）。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }

export default [
  {
    path: '/agent_fleet_console',
    component: Layout,
    meta: { title: 'Agent Fleet Console 多智能体编排控制台', i18nKey: 'menu.agent_fleet_console' },
    children: [
      {
        path: 'fleet',
        component: GroupView,
        meta: { title: '舰队管理', i18nKey: 'menu.agent_fleet_console.fleet', icon: 'Monitor' },
        children: [
          {
            path: 'agent_fleet/list',
            name: 'AgentFleet',
            component: () => import('@/views/agent_fleet/index.vue'),
            meta: { title: '智能体舰队', i18nKey: 'menu.agent_fleet_console.fleet.agent_fleet' }
          },
          {
            path: 'agent_member/list',
            name: 'AgentMember',
            component: () => import('@/views/agent_member/index.vue'),
            meta: { title: '智能体成员', i18nKey: 'menu.agent_fleet_console.fleet.agent_member' }
          },
          {
            path: 'agent_role/list',
            name: 'AgentRole',
            component: () => import('@/views/agent_role/index.vue'),
            meta: { title: '智能体角色', i18nKey: 'menu.agent_fleet_console.fleet.agent_role' }
          },
          {
            path: 'agent_capability/list',
            name: 'AgentCapability',
            component: () => import('@/views/agent_capability/index.vue'),
            meta: { title: '能力声明', i18nKey: 'menu.agent_fleet_console.fleet.agent_capability' }
          }
        ]
      },
      {
        path: 'task',
        component: GroupView,
        meta: { title: '任务调度', i18nKey: 'menu.agent_fleet_console.task', icon: 'List' },
        children: [
          {
            path: 'task_board/list',
            name: 'TaskBoard',
            component: () => import('@/views/task_board/index.vue'),
            meta: { title: '任务看板', i18nKey: 'menu.agent_fleet_console.task.task_board' }
          },
          {
            path: 'af_task_item/list',
            name: 'AfTaskItem',
            component: () => import('@/views/af_task_item/index.vue'),
            meta: { title: '任务项', i18nKey: 'menu.agent_fleet_console.task.af_task_item' }
          },
          {
            path: 'task_dependency/list',
            name: 'TaskDependency',
            component: () => import('@/views/task_dependency/index.vue'),
            meta: { title: '任务依赖', i18nKey: 'menu.agent_fleet_console.task.task_dependency' }
          },
          {
            path: 'task_assignment/list',
            name: 'TaskAssignment',
            component: () => import('@/views/task_assignment/index.vue'),
            meta: { title: '任务分派', i18nKey: 'menu.agent_fleet_console.task.task_assignment' }
          },
          {
            path: 'task_checkpoint/list',
            name: 'TaskCheckpoint',
            component: () => import('@/views/task_checkpoint/index.vue'),
            meta: { title: '任务检查点', i18nKey: 'menu.agent_fleet_console.task.task_checkpoint' }
          }
        ]
      },
      {
        path: 'budget',
        component: GroupView,
        meta: { title: '预算成本', i18nKey: 'menu.agent_fleet_console.budget', icon: 'Money' },
        children: [
          {
            path: 'budget_plan/list',
            name: 'BudgetPlan',
            component: () => import('@/views/budget_plan/index.vue'),
            meta: { title: '预算计划', i18nKey: 'menu.agent_fleet_console.budget.budget_plan' }
          },
          {
            path: 'budget_ledger/list',
            name: 'BudgetLedger',
            component: () => import('@/views/budget_ledger/index.vue'),
            meta: { title: '预算流水', i18nKey: 'menu.agent_fleet_console.budget.budget_ledger' }
          },
          {
            path: 'cost_record/list',
            name: 'CostRecord',
            component: () => import('@/views/cost_record/index.vue'),
            meta: { title: '成本记录', i18nKey: 'menu.agent_fleet_console.budget.cost_record' }
          },
          {
            path: 'cost_alert/list',
            name: 'CostAlert',
            component: () => import('@/views/cost_alert/index.vue'),
            meta: { title: '成本告警', i18nKey: 'menu.agent_fleet_console.budget.cost_alert' }
          }
        ]
      },
      {
        path: 'approval',
        component: GroupView,
        meta: { title: '审批治理', i18nKey: 'menu.agent_fleet_console.approval', icon: 'Stamp' },
        children: [
          {
            path: 'approval_flow/list',
            name: 'ApprovalFlow',
            component: () => import('@/views/approval_flow/index.vue'),
            meta: { title: '审批流程', i18nKey: 'menu.agent_fleet_console.approval.approval_flow' }
          },
          {
            path: 'approval_request/list',
            name: 'ApprovalRequest',
            component: () => import('@/views/approval_request/index.vue'),
            meta: { title: '审批请求', i18nKey: 'menu.agent_fleet_console.approval.approval_request' }
          },
          {
            path: 'approval_step/list',
            name: 'ApprovalStep',
            component: () => import('@/views/approval_step/index.vue'),
            meta: { title: '审批步骤', i18nKey: 'menu.agent_fleet_console.approval.approval_step' }
          },
          {
            path: 'approval_decision/list',
            name: 'ApprovalDecision',
            component: () => import('@/views/approval_decision/index.vue'),
            meta: { title: '审批决策', i18nKey: 'menu.agent_fleet_console.approval.approval_decision' }
          }
        ]
      },
      {
        path: 'runtime',
        component: GroupView,
        meta: { title: '运行环境', i18nKey: 'menu.agent_fleet_console.runtime', icon: 'Cpu' },
        children: [
          {
            path: 'run_session/list',
            name: 'RunSession',
            component: () => import('@/views/run_session/index.vue'),
            meta: { title: '运行会话', i18nKey: 'menu.agent_fleet_console.runtime.run_session' }
          },
          {
            path: 'run_log/list',
            name: 'RunLog',
            component: () => import('@/views/run_log/index.vue'),
            meta: { title: '运行日志', i18nKey: 'menu.agent_fleet_console.runtime.run_log' }
          },
          {
            path: 'run_trace/list',
            name: 'RunTrace',
            component: () => import('@/views/run_trace/index.vue'),
            meta: { title: '执行轨迹', i18nKey: 'menu.agent_fleet_console.runtime.run_trace' }
          },
          {
            path: 'run_snapshot/list',
            name: 'RunSnapshot',
            component: () => import('@/views/run_snapshot/index.vue'),
            meta: { title: '运行快照', i18nKey: 'menu.agent_fleet_console.runtime.run_snapshot' }
          }
        ]
      },
      {
        path: 'model',
        component: GroupView,
        meta: { title: '模型路由', i18nKey: 'menu.agent_fleet_console.model', icon: 'Connection' },
        children: [
          {
            path: 'model_provider/list',
            name: 'ModelProvider',
            component: () => import('@/views/model_provider/index.vue'),
            meta: { title: '模型供应商', i18nKey: 'menu.agent_fleet_console.model.model_provider' }
          },
          {
            path: 'model_endpoint/list',
            name: 'ModelEndpoint',
            component: () => import('@/views/model_endpoint/index.vue'),
            meta: { title: '模型端点', i18nKey: 'menu.agent_fleet_console.model.model_endpoint' }
          },
          {
            path: 'model_route/list',
            name: 'ModelRoute',
            component: () => import('@/views/model_route/index.vue'),
            meta: { title: '路由规则', i18nKey: 'menu.agent_fleet_console.model.model_route' }
          },
          {
            path: 'model_usage/list',
            name: 'ModelUsage',
            component: () => import('@/views/model_usage/index.vue'),
            meta: { title: '用量统计', i18nKey: 'menu.agent_fleet_console.model.model_usage' }
          }
        ]
      },
      {
        path: 'tool',
        component: GroupView,
        meta: { title: '工具注册', i18nKey: 'menu.agent_fleet_console.tool', icon: 'SetUp' },
        children: [
          {
            path: 'tool_registry/list',
            name: 'ToolRegistry',
            component: () => import('@/views/tool_registry/index.vue'),
            meta: { title: '工具注册表', i18nKey: 'menu.agent_fleet_console.tool.tool_registry' }
          },
          {
            path: 'tool_permission/list',
            name: 'ToolPermission',
            component: () => import('@/views/tool_permission/index.vue'),
            meta: { title: '工具权限', i18nKey: 'menu.agent_fleet_console.tool.tool_permission' }
          },
          {
            path: 'tool_invocation/list',
            name: 'ToolInvocation',
            component: () => import('@/views/tool_invocation/index.vue'),
            meta: { title: '工具调用', i18nKey: 'menu.agent_fleet_console.tool.tool_invocation' }
          },
          {
            path: 'mcp_server/list',
            name: 'McpServer',
            component: () => import('@/views/mcp_server/index.vue'),
            meta: { title: 'MCP服务器', i18nKey: 'menu.agent_fleet_console.tool.mcp_server' }
          }
        ]
      },
      {
        path: 'workflow',
        component: GroupView,
        meta: { title: '编排规则', i18nKey: 'menu.agent_fleet_console.workflow', icon: 'Share' },
        children: [
          {
            path: 'workflow_definition/list',
            name: 'WorkflowDefinition',
            component: () => import('@/views/workflow_definition/index.vue'),
            meta: { title: '工作流定义', i18nKey: 'menu.agent_fleet_console.workflow.workflow_definition' }
          },
          {
            path: 'workflow_node/list',
            name: 'WorkflowNode',
            component: () => import('@/views/workflow_node/index.vue'),
            meta: { title: '工作流节点', i18nKey: 'menu.agent_fleet_console.workflow.workflow_node' }
          },
          {
            path: 'workflow_run/list',
            name: 'WorkflowRun',
            component: () => import('@/views/workflow_run/index.vue'),
            meta: { title: '工作流运行', i18nKey: 'menu.agent_fleet_console.workflow.workflow_run' }
          }
        ]
      },
      {
        path: 'team',
        component: GroupView,
        meta: { title: '团队协作', i18nKey: 'menu.agent_fleet_console.team', icon: 'UserFilled' },
        children: [
          {
            path: 'team_space/list',
            name: 'TeamSpace',
            component: () => import('@/views/team_space/index.vue'),
            meta: { title: '团队空间', i18nKey: 'menu.agent_fleet_console.team.team_space' }
          },
          {
            path: 'team_member/list',
            name: 'TeamMember',
            component: () => import('@/views/team_member/index.vue'),
            meta: { title: '团队成员', i18nKey: 'menu.agent_fleet_console.team.team_member' }
          },
          {
            path: 'team_invitation/list',
            name: 'TeamInvitation',
            component: () => import('@/views/team_invitation/index.vue'),
            meta: { title: '团队邀请', i18nKey: 'menu.agent_fleet_console.team.team_invitation' }
          }
        ]
      },
      {
        path: 'observability',
        component: GroupView,
        meta: { title: '可观测性', i18nKey: 'menu.agent_fleet_console.observability', icon: 'DataLine' },
        children: [
          {
            path: 'af_metric_daily/list',
            name: 'AfMetricDaily',
            component: () => import('@/views/af_metric_daily/index.vue'),
            meta: { title: '运营指标日报', i18nKey: 'menu.agent_fleet_console.observability.af_metric_daily' }
          },
          {
            path: 'af_alert_rule/list',
            name: 'AfAlertRule',
            component: () => import('@/views/af_alert_rule/index.vue'),
            meta: { title: '告警规则', i18nKey: 'menu.agent_fleet_console.observability.af_alert_rule' }
          }
        ]
      },
      {
        path: 'audit',
        component: GroupView,
        meta: { title: '审计合规', i18nKey: 'menu.agent_fleet_console.audit', icon: 'DocumentChecked' },
        children: [
          {
            path: 'audit_log/list',
            name: 'AuditLog',
            component: () => import('@/views/audit_log/index.vue'),
            meta: { title: '审计日志', i18nKey: 'menu.agent_fleet_console.audit.audit_log' }
          },
          {
            path: 'compliance_check/list',
            name: 'ComplianceCheck',
            component: () => import('@/views/compliance_check/index.vue'),
            meta: { title: '合规检查', i18nKey: 'menu.agent_fleet_console.audit.compliance_check' }
          }
        ]
      }
    ]
  },
]
