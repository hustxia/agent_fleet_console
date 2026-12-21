<template>
  <div class="dash">
    <!-- 顶部欢迎 -->
    <div class="hero">
      <div class="hero-left">
        <div class="hero-tag">AGENT FLEET CONSOLE</div>
        <h1>多智能体编排控制台</h1>
        <p>把 AI Agent 当团队来管理：舰队编组、任务看板、预算成本、审批治理与运行观测，一屏掌控。</p>
      </div>
      <div class="hero-right">
        <div class="hero-stat"><span class="hero-num">{{ kpi.agents }}</span><span class="hero-label">在线智能体</span></div>
        <div class="hero-stat"><span class="hero-num">{{ kpi.running }}</span><span class="hero-label">进行中任务</span></div>
        <div class="hero-stat"><span class="hero-num">{{ kpi.successRate }}%</span><span class="hero-label">任务成功率</span></div>
      </div>
    </div>

    <!-- KPI 卡片 -->
    <el-row :gutter="16" class="kpi-row">
      <el-col v-for="c in cards" :key="c.title" :span="6">
        <div class="kpi-card">
          <div class="kpi-icon" :style="{ background: c.bg, color: c.color }">
            <el-icon :size="22"><component :is="c.icon" /></el-icon>
          </div>
          <div class="kpi-body">
            <div class="kpi-title">{{ c.title }}</div>
            <div class="kpi-value">{{ c.value }}<span class="kpi-unit">{{ c.unit }}</span></div>
            <div class="kpi-foot">{{ c.foot }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="16">
      <!-- 任务与成本趋势 -->
      <el-col :span="16">
        <div class="panel">
          <div class="panel-head">
            <span class="panel-title">任务与成本趋势</span>
            <span class="panel-sub">近 {{ trend.length }} 天</span>
          </div>
          <div class="chart-wrap">
            <div class="chart-legend">
              <span><i class="dot dot-blue"></i>完成任务</span>
              <span><i class="dot dot-red"></i>成本（元）</span>
            </div>
            <div class="chart">
              <div class="grid-line" v-for="n in 4" :key="n" :style="{ bottom: ((n-1)*25) + '%' }"></div>
              <div class="bar-group" v-for="d in trend" :key="d.statDate">
                <div class="bar bar-task" :style="{ height: barHeight(d.taskCompleted, maxTask) }" :title="d.statDate + ' 完成 ' + d.taskCompleted + ' 个任务'"></div>
                <div class="bar bar-cost" :style="{ height: barHeight(d.totalCost, maxCost) }" :title="d.statDate + ' 成本 ¥' + d.totalCost"></div>
                <div class="bar-label">{{ d.statDate.slice(5) }}</div>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 舰队预算使用 -->
      <el-col :span="8">
        <div class="panel">
          <div class="panel-head"><span class="panel-title">舰队预算使用</span></div>
          <div class="budget-list">
            <div class="budget-item" v-for="f in plans" :key="f.id">
              <div class="budget-top">
                <span class="budget-name">{{ f.planName }}</span>
                <span class="budget-pct" :class="{ over: pct(f.usedAmount, f.totalAmount) >= 100 }">{{ pct(f.usedAmount, f.totalAmount) }}%</span>
              </div>
              <div class="budget-track">
                <div class="budget-fill" :style="{ width: Math.min(pct(f.usedAmount, f.totalAmount), 100) + '%', background: barColor(pct(f.usedAmount, f.totalAmount)) }"></div>
              </div>
              <div class="budget-foot">¥{{ Number(f.usedAmount).toLocaleString() }} / ¥{{ Number(f.totalAmount).toLocaleString() }}</div>
            </div>
            <div v-if="!plans.length" class="empty">暂无预算数据</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="16">
      <!-- 任务状态 -->
      <el-col :span="8">
        <div class="panel">
          <div class="panel-head"><span class="panel-title">任务状态分布</span></div>
          <div class="status-list">
            <div class="status-item" v-for="s in taskStatus" :key="s.label">
              <span class="status-label"><i :style="{ background: s.color }"></i>{{ s.label }}</span>
              <span class="status-count">{{ s.count }}</span>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 智能体成员 -->
      <el-col :span="8">
        <div class="panel">
          <div class="panel-head"><span class="panel-title">智能体成员</span><span class="panel-sub">共 {{ members.length }} 个</span></div>
          <div class="member-list">
            <div class="member-item" v-for="m in members.slice(0, 6)" :key="m.id">
              <div class="member-avatar">{{ m.agentName.slice(0, 1) }}</div>
              <div class="member-info">
                <div class="member-name">{{ m.agentName }}</div>
                <div class="member-meta">{{ m.agentType }} · ¥{{ m.hourlyRate }}/h</div>
              </div>
              <span class="member-status" :class="{ off: m.status === 0 }">{{ m.status === 1 ? '在线' : '停用' }}</span>
            </div>
            <div v-if="!members.length" class="empty">暂无成员数据</div>
          </div>
        </div>
      </el-col>

      <!-- 业务域快捷入口 -->
      <el-col :span="8">
        <div class="panel">
          <div class="panel-head"><span class="panel-title">业务域快捷入口</span></div>
          <div class="shortcut-grid">
            <div class="shortcut" v-for="d in domains" :key="d.code" @click="$router.push(d.path)">
              <el-icon :size="18"><component :is="d.icon" /></el-icon>
              <span>{{ d.name }}</span>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getAfMetricDailyList } from '@/api/af_metric_daily'
import { getAgentFleetList } from '@/api/agent_fleet'
import { getAgentMemberList } from '@/api/agent_member'
import { getAfTaskItemList } from '@/api/af_task_item'
import { getBudgetPlanList } from '@/api/budget_plan'

export default {
  name: 'Home',
  data() {
    return {
      kpi: { agents: 0, running: 0, successRate: 0 },
      trend: [],
      fleets: [],
      plans: [],
      members: [],
      tasks: [],
      domains: [
        { code: 'fleet', name: '舰队管理', icon: 'Monitor', path: '/agent_fleet_console/fleet/agent_fleet/list' },
        { code: 'task', name: '任务调度', icon: 'List', path: '/agent_fleet_console/task/af_task_item/list' },
        { code: 'budget', name: '预算成本', icon: 'Money', path: '/agent_fleet_console/budget/budget_plan/list' },
        { code: 'approval', name: '审批治理', icon: 'Stamp', path: '/agent_fleet_console/approval/approval_request/list' },
        { code: 'runtime', name: '运行环境', icon: 'Cpu', path: '/agent_fleet_console/runtime/run_session/list' },
        { code: 'model', name: '模型路由', icon: 'Connection', path: '/agent_fleet_console/model/model_endpoint/list' },
        { code: 'tool', name: '工具注册', icon: 'SetUp', path: '/agent_fleet_console/tool/tool_registry/list' },
        { code: 'workflow', name: '编排规则', icon: 'Share', path: '/agent_fleet_console/workflow/workflow_definition/list' },
        { code: 'team', name: '团队协作', icon: 'UserFilled', path: '/agent_fleet_console/team/team_space/list' },
        { code: 'observability', name: '可观测性', icon: 'DataLine', path: '/agent_fleet_console/observability/af_metric_daily/list' },
        { code: 'audit', name: '审计合规', icon: 'DocumentChecked', path: '/agent_fleet_console/audit/audit_log/list' },
      ],
    }
  },
  computed: {
    maxTask() { return Math.max(1, ...this.trend.map(d => d.taskCompleted || 0)) },
    maxCost() { return Math.max(1, ...this.trend.map(d => Number(d.totalCost) || 0)) },
    cards() {
      const totalBudget = this.plans.reduce((s, f) => s + (Number(f.totalAmount) || 0), 0)
      const usedBudget = this.plans.reduce((s, f) => s + (Number(f.usedAmount) || 0), 0)
      const done = this.tasks.filter(t => t.status === 3).length
      const totalCost = this.trend.reduce((s, d) => s + (Number(d.totalCost) || 0), 0)
      return [
        { title: '舰队总数', value: this.fleets.length, unit: ' 个', foot: '覆盖研发/运营/数据/支持', icon: 'Monitor', bg: '#e8f1ff', color: '#2b6cb0' },
        { title: '智能体成员', value: this.kpi.agents, unit: ' 个', foot: `${this.members.filter(m => m.status === 1).length} 个在线`, icon: 'Avatar', bg: '#e8f8f0', color: '#25936b' },
        { title: '预算使用率', value: totalBudget ? Math.round(usedBudget / totalBudget * 100) : 0, unit: '%', foot: `¥${Math.round(usedBudget).toLocaleString()} / ¥${Math.round(totalBudget).toLocaleString()}`, icon: 'Money', bg: '#fff4e5', color: '#c77700' },
        { title: '近 7 日总成本', value: '¥' + Math.round(totalCost).toLocaleString(), unit: '', foot: `${done} 个任务已完成`, icon: 'TrendCharts', bg: '#f3eaff', color: '#7c4dbe' },
      ]
    },
    taskStatus() {
      const map = { 0: '草稿', 1: '待执行', 2: '进行中', 3: '已完成', 4: '失败' }
      const color = { 0: '#909399', 1: '#e6a23c', 2: '#409eff', 3: '#67c23a', 4: '#f56c6c' }
      return Object.keys(map).map(k => ({
        label: map[k], color: color[k],
        count: this.tasks.filter(t => t.status === Number(k)).length,
      }))
    },
  },
  mounted() { this.load() },
  methods: {
    async load() {
      const p = { pageNum: 1, pageSize: 100 }
      try {
        const [m, f, a, t, bp] = await Promise.all([
          getAfMetricDailyList(p), getAgentFleetList(p), getAgentMemberList(p), getAfTaskItemList(p), getBudgetPlanList(p),
        ])
        this.trend = ((m.data && m.data.list) || []).slice().reverse()
        this.fleets = (f.data && f.data.list) || []
        this.members = (a.data && a.data.list) || []
        this.tasks = (t.data && t.data.list) || []
        this.plans = (bp.data && bp.data.list) || []
        const last = this.trend[this.trend.length - 1] || {}
        this.kpi = {
          agents: this.members.filter(x => x.status === 1).length,
          running: this.tasks.filter(x => x.status === 2).length,
          successRate: last.successRate || 0,
        }
      } catch (e) { /* 页面静默降级，不影响导航 */ }
    },
    barHeight(v, max) { return Math.max(3, (Number(v || 0) / max * 100)) + '%' },
    pct(used, total) { return total ? Math.round(Number(used) / Number(total) * 100) : 0 },
    barColor(p) { return p >= 100 ? '#f56c6c' : p >= 80 ? '#e6a23c' : '#409eff' },
  },
}
</script>

<style scoped>
.dash { padding: 4px 2px 20px; }
.hero { background: linear-gradient(120deg,#1a2a4f 0%,#24406e 55%,#2b6cb0 100%); border-radius: 14px; padding: 28px 32px; color: #fff; display: flex; justify-content: space-between; align-items: center; margin-bottom: 18px; }
.hero-tag { display: inline-block; font-size: 11px; letter-spacing: 2px; color: #8fb8ff; border: 1px solid #4a6da8; border-radius: 20px; padding: 3px 12px; margin-bottom: 12px; }
.hero h1 { font-size: 26px; margin: 0 0 8px; font-weight: 700; }
.hero p { margin: 0; color: #c5d6f0; font-size: 13px; max-width: 560px; line-height: 1.6; }
.hero-right { display: flex; gap: 28px; }
.hero-stat { text-align: center; }
.hero-num { display: block; font-size: 30px; font-weight: 700; }
.hero-label { font-size: 12px; color: #a9c2e8; }
.kpi-row { margin-bottom: 16px; }
.kpi-card { background: #fff; border-radius: 12px; padding: 20px; display: flex; align-items: center; gap: 16px; box-shadow: 0 2px 12px rgba(20,40,80,.06); }
.kpi-icon { width: 48px; height: 48px; border-radius: 12px; display: flex; align-items: center; justify-content: center; flex-shrink: 0; }
.kpi-title { font-size: 13px; color: #8492a6; }
.kpi-value { font-size: 24px; font-weight: 700; color: #1f2d3d; margin: 4px 0; }
.kpi-unit { font-size: 13px; font-weight: 400; color: #8492a6; }
.kpi-foot { font-size: 11px; color: #a0aab8; }
.panel { background: #fff; border-radius: 12px; padding: 18px 20px; box-shadow: 0 2px 12px rgba(20,40,80,.06); margin-bottom: 16px; min-height: 260px; }
.panel-head { display: flex; align-items: baseline; justify-content: space-between; margin-bottom: 16px; }
.panel-title { font-size: 15px; font-weight: 700; color: #1f2d3d; }
.panel-sub { font-size: 12px; color: #a0aab8; }
.chart-wrap { position: relative; }
.chart-legend { display: flex; gap: 18px; font-size: 12px; color: #8492a6; margin-bottom: 12px; }
.dot { display: inline-block; width: 9px; height: 9px; border-radius: 2px; margin-right: 5px; }
.dot-blue { background: #409eff; } .dot-red { background: #f56c6c; }
.chart { height: 190px; display: flex; align-items: flex-end; gap: 8px; padding: 0 6px 22px; position: relative; border-bottom: 1px solid #e8ecf2; }
.grid-line { position: absolute; left: 0; right: 0; border-top: 1px dashed #eef1f5; }
.bar-group { flex: 1; display: flex; align-items: flex-end; justify-content: center; gap: 3px; height: 100%; position: relative; z-index: 1; }
.bar { width: 9px; border-radius: 3px 3px 0 0; min-height: 3px; transition: height .4s; }
.bar-task { background: #409eff; } .bar-cost { background: #f56c6c; }
.bar-label { position: absolute; bottom: -20px; font-size: 10px; color: #a0aab8; white-space: nowrap; }
.budget-item { margin-bottom: 16px; }
.budget-top { display: flex; justify-content: space-between; font-size: 13px; margin-bottom: 6px; }
.budget-name { color: #1f2d3d; font-weight: 600; }
.budget-pct { color: #409eff; font-weight: 700; } .budget-pct.over { color: #f56c6c; }
.budget-track { height: 8px; background: #eef1f5; border-radius: 4px; overflow: hidden; }
.budget-fill { height: 100%; border-radius: 4px; transition: width .4s; }
.budget-foot { font-size: 11px; color: #a0aab8; margin-top: 5px; }
.status-item { display: flex; justify-content: space-between; padding: 10px 4px; border-bottom: 1px solid #f0f2f5; font-size: 13px; }
.status-label i { display: inline-block; width: 9px; height: 9px; border-radius: 50%; margin-right: 8px; }
.status-count { font-weight: 700; color: #1f2d3d; }
.member-item { display: flex; align-items: center; gap: 10px; padding: 8px 0; border-bottom: 1px solid #f0f2f5; }
.member-avatar { width: 32px; height: 32px; border-radius: 8px; background: #e8f1ff; color: #2b6cb0; display: flex; align-items: center; justify-content: center; font-weight: 700; flex-shrink: 0; }
.member-info { flex: 1; min-width: 0; }
.member-name { font-size: 13px; color: #1f2d3d; font-weight: 600; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.member-meta { font-size: 11px; color: #a0aab8; }
.member-status { font-size: 11px; color: #25936b; } .member-status.off { color: #c0c4cc; }
.shortcut-grid { display: grid; grid-template-columns: repeat(2,1fr); gap: 8px; }
.shortcut { display: flex; align-items: center; gap: 7px; padding: 10px; background: #f7f9fc; border-radius: 8px; font-size: 12px; color: #42526e; cursor: pointer; transition: all .2s; }
.shortcut:hover { background: #e8f1ff; color: #2b6cb0; transform: translateY(-1px); }
.empty { color: #c0c4cc; font-size: 12px; text-align: center; padding: 30px 0; }
</style>
