-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-21 11:42:38
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】Agent Fleet Console 多智能体编排控制台
SET @dir_sys_agent_fleet_console = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = 'Agent Fleet Console 多智能体编排控制台' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, 'Agent Fleet Console 多智能体编排控制台', '/agent_fleet_console', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_agent_fleet_console IS NULL;
SET @dir_sys_agent_fleet_console = COALESCE(@dir_sys_agent_fleet_console, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '其他', '/agent_fleet_console/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】系统管理
SET @dir_grp_system = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '系统管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '系统管理', '/agent_fleet_console/system', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_system IS NULL;
SET @dir_grp_system = COALESCE(@dir_grp_system, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '调度作业', '/agent_fleet_console/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- 【二级】计费管理
SET @dir_grp_charge = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '计费管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '计费管理', '/agent_fleet_console/charge', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_charge IS NULL;
SET @dir_grp_charge = COALESCE(@dir_grp_charge, LAST_INSERT_ID());

-- 【二级】流程管理
SET @dir_grp_flow = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '流程管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '流程管理', '/agent_fleet_console/flow', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_flow IS NULL;
SET @dir_grp_flow = COALESCE(@dir_grp_flow, LAST_INSERT_ID());

-- 【二级】决策分析
SET @dir_grp_jcfx = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '决策分析' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '决策分析', '/agent_fleet_console/jcfx', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_jcfx IS NULL;
SET @dir_grp_jcfx = COALESCE(@dir_grp_jcfx, LAST_INSERT_ID());

-- 【二级】客户管理
SET @dir_grp_customer = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_fleet_console AND name = '客户管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_fleet_console, '客户管理', '/agent_fleet_console/customer', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_customer IS NULL;
SET @dir_grp_customer = COALESCE(@dir_grp_customer, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- Agent Fleet Console 多智能体编排控制台 / 其他 / 智能体舰队（agent_fleet）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '智能体舰队', '/agent_fleet_console/other/agent_fleet/list', 'agent_fleet/index', 'agent_fleet_console_agent_fleet:list', 2, 1, 1, 0);
SET @menu_agent_fleet = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_fleet, '新增', NULL, NULL, 'agent_fleet_console_agent_fleet:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_fleet, '修改', NULL, NULL, 'agent_fleet_console_agent_fleet:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_fleet, '删除', NULL, NULL, 'agent_fleet_console_agent_fleet:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_fleet, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 智能体成员（agent_member）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '智能体成员', '/agent_fleet_console/other/agent_member/list', 'agent_member/index', 'agent_fleet_console_agent_member:list', 2, 1, 1, 0);
SET @menu_agent_member = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_member, '新增', NULL, NULL, 'agent_fleet_console_agent_member:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_member, '修改', NULL, NULL, 'agent_fleet_console_agent_member:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_member, '删除', NULL, NULL, 'agent_fleet_console_agent_member:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_member, 0);

-- Agent Fleet Console 多智能体编排控制台 / 系统管理 / 智能体角色（agent_role）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '智能体角色', '/agent_fleet_console/system/agent_role/list', 'agent_role/index', 'agent_fleet_console_agent_role:list', 2, 1, 1, 0);
SET @menu_agent_role = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_role, '新增', NULL, NULL, 'agent_fleet_console_agent_role:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_role, '修改', NULL, NULL, 'agent_fleet_console_agent_role:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_role, '删除', NULL, NULL, 'agent_fleet_console_agent_role:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_role, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 能力声明（agent_capability）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '能力声明', '/agent_fleet_console/other/agent_capability/list', 'agent_capability/index', 'agent_fleet_console_agent_capability:list', 2, 1, 1, 0);
SET @menu_agent_capability = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_capability, '新增', NULL, NULL, 'agent_fleet_console_agent_capability:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_capability, '修改', NULL, NULL, 'agent_fleet_console_agent_capability:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_capability, '删除', NULL, NULL, 'agent_fleet_console_agent_capability:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_capability, 0);

-- Agent Fleet Console 多智能体编排控制台 / 调度作业 / 任务看板（task_board）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务看板', '/agent_fleet_console/dispatch/task_board/list', 'task_board/index', 'agent_fleet_console_task_board:list', 2, 1, 1, 0);
SET @menu_task_board = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_board, '新增', NULL, NULL, 'agent_fleet_console_task_board:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_board, '修改', NULL, NULL, 'agent_fleet_console_task_board:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_board, '删除', NULL, NULL, 'agent_fleet_console_task_board:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task_board, 0);

-- Agent Fleet Console 多智能体编排控制台 / 调度作业 / 任务项（af_task_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务项', '/agent_fleet_console/dispatch/af_task_item/list', 'af_task_item/index', 'agent_fleet_console_af_task_item:list', 2, 1, 1, 0);
SET @menu_af_task_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_task_item, '新增', NULL, NULL, 'agent_fleet_console_af_task_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_task_item, '修改', NULL, NULL, 'agent_fleet_console_af_task_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_task_item, '删除', NULL, NULL, 'agent_fleet_console_af_task_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_af_task_item, 0);

-- Agent Fleet Console 多智能体编排控制台 / 调度作业 / 任务依赖（task_dependency）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务依赖', '/agent_fleet_console/dispatch/task_dependency/list', 'task_dependency/index', 'agent_fleet_console_task_dependency:list', 2, 1, 1, 0);
SET @menu_task_dependency = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_dependency, '新增', NULL, NULL, 'agent_fleet_console_task_dependency:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_dependency, '修改', NULL, NULL, 'agent_fleet_console_task_dependency:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_dependency, '删除', NULL, NULL, 'agent_fleet_console_task_dependency:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task_dependency, 0);

-- Agent Fleet Console 多智能体编排控制台 / 调度作业 / 任务分派（task_assignment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务分派', '/agent_fleet_console/dispatch/task_assignment/list', 'task_assignment/index', 'agent_fleet_console_task_assignment:list', 2, 1, 1, 0);
SET @menu_task_assignment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_assignment, '新增', NULL, NULL, 'agent_fleet_console_task_assignment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_assignment, '修改', NULL, NULL, 'agent_fleet_console_task_assignment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_assignment, '删除', NULL, NULL, 'agent_fleet_console_task_assignment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task_assignment, 0);

-- Agent Fleet Console 多智能体编排控制台 / 调度作业 / 任务检查点（task_checkpoint）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务检查点', '/agent_fleet_console/dispatch/task_checkpoint/list', 'task_checkpoint/index', 'agent_fleet_console_task_checkpoint:list', 2, 1, 1, 0);
SET @menu_task_checkpoint = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_checkpoint, '新增', NULL, NULL, 'agent_fleet_console_task_checkpoint:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_checkpoint, '修改', NULL, NULL, 'agent_fleet_console_task_checkpoint:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_checkpoint, '删除', NULL, NULL, 'agent_fleet_console_task_checkpoint:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task_checkpoint, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 预算计划（budget_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '预算计划', '/agent_fleet_console/other/budget_plan/list', 'budget_plan/index', 'agent_fleet_console_budget_plan:list', 2, 1, 1, 0);
SET @menu_budget_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_plan, '新增', NULL, NULL, 'agent_fleet_console_budget_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_plan, '修改', NULL, NULL, 'agent_fleet_console_budget_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_plan, '删除', NULL, NULL, 'agent_fleet_console_budget_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_budget_plan, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 预算流水（budget_ledger）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '预算流水', '/agent_fleet_console/other/budget_ledger/list', 'budget_ledger/index', 'agent_fleet_console_budget_ledger:list', 2, 1, 1, 0);
SET @menu_budget_ledger = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_ledger, '新增', NULL, NULL, 'agent_fleet_console_budget_ledger:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_ledger, '修改', NULL, NULL, 'agent_fleet_console_budget_ledger:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_budget_ledger, '删除', NULL, NULL, 'agent_fleet_console_budget_ledger:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_budget_ledger, 0);

-- Agent Fleet Console 多智能体编排控制台 / 计费管理 / 成本记录（cost_record）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '成本记录', '/agent_fleet_console/charge/cost_record/list', 'cost_record/index', 'agent_fleet_console_cost_record:list', 2, 1, 1, 0);
SET @menu_cost_record = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_record, '新增', NULL, NULL, 'agent_fleet_console_cost_record:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_record, '修改', NULL, NULL, 'agent_fleet_console_cost_record:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_record, '删除', NULL, NULL, 'agent_fleet_console_cost_record:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cost_record, 0);

-- Agent Fleet Console 多智能体编排控制台 / 计费管理 / 成本告警（cost_alert）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '成本告警', '/agent_fleet_console/charge/cost_alert/list', 'cost_alert/index', 'agent_fleet_console_cost_alert:list', 2, 1, 1, 0);
SET @menu_cost_alert = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_alert, '新增', NULL, NULL, 'agent_fleet_console_cost_alert:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_alert, '修改', NULL, NULL, 'agent_fleet_console_cost_alert:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cost_alert, '删除', NULL, NULL, 'agent_fleet_console_cost_alert:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cost_alert, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 审批流程（approval_flow）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '审批流程', '/agent_fleet_console/flow/approval_flow/list', 'approval_flow/index', 'agent_fleet_console_approval_flow:list', 2, 1, 1, 0);
SET @menu_approval_flow = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_flow, '新增', NULL, NULL, 'agent_fleet_console_approval_flow:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_flow, '修改', NULL, NULL, 'agent_fleet_console_approval_flow:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_flow, '删除', NULL, NULL, 'agent_fleet_console_approval_flow:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval_flow, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 审批请求（approval_request）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '审批请求', '/agent_fleet_console/flow/approval_request/list', 'approval_request/index', 'agent_fleet_console_approval_request:list', 2, 1, 1, 0);
SET @menu_approval_request = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_request, '新增', NULL, NULL, 'agent_fleet_console_approval_request:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_request, '修改', NULL, NULL, 'agent_fleet_console_approval_request:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_request, '删除', NULL, NULL, 'agent_fleet_console_approval_request:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval_request, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 审批步骤（approval_step）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '审批步骤', '/agent_fleet_console/flow/approval_step/list', 'approval_step/index', 'agent_fleet_console_approval_step:list', 2, 1, 1, 0);
SET @menu_approval_step = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_step, '新增', NULL, NULL, 'agent_fleet_console_approval_step:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_step, '修改', NULL, NULL, 'agent_fleet_console_approval_step:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_step, '删除', NULL, NULL, 'agent_fleet_console_approval_step:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval_step, 0);

-- Agent Fleet Console 多智能体编排控制台 / 决策分析 / 审批决策（approval_decision）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_jcfx, '审批决策', '/agent_fleet_console/jcfx/approval_decision/list', 'approval_decision/index', 'agent_fleet_console_approval_decision:list', 2, 1, 1, 0);
SET @menu_approval_decision = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_decision, '新增', NULL, NULL, 'agent_fleet_console_approval_decision:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_decision, '修改', NULL, NULL, 'agent_fleet_console_approval_decision:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_decision, '删除', NULL, NULL, 'agent_fleet_console_approval_decision:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval_decision, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 运行会话（run_session）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '运行会话', '/agent_fleet_console/other/run_session/list', 'run_session/index', 'agent_fleet_console_run_session:list', 2, 1, 1, 0);
SET @menu_run_session = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_session, '新增', NULL, NULL, 'agent_fleet_console_run_session:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_session, '修改', NULL, NULL, 'agent_fleet_console_run_session:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_session, '删除', NULL, NULL, 'agent_fleet_console_run_session:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_run_session, 0);

-- Agent Fleet Console 多智能体编排控制台 / 系统管理 / 运行日志（run_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '运行日志', '/agent_fleet_console/system/run_log/list', 'run_log/index', 'agent_fleet_console_run_log:list', 2, 1, 1, 0);
SET @menu_run_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_log, '新增', NULL, NULL, 'agent_fleet_console_run_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_log, '修改', NULL, NULL, 'agent_fleet_console_run_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_log, '删除', NULL, NULL, 'agent_fleet_console_run_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_run_log, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 执行轨迹（run_trace）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '执行轨迹', '/agent_fleet_console/other/run_trace/list', 'run_trace/index', 'agent_fleet_console_run_trace:list', 2, 1, 1, 0);
SET @menu_run_trace = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_trace, '新增', NULL, NULL, 'agent_fleet_console_run_trace:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_trace, '修改', NULL, NULL, 'agent_fleet_console_run_trace:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_trace, '删除', NULL, NULL, 'agent_fleet_console_run_trace:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_run_trace, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 运行快照（run_snapshot）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '运行快照', '/agent_fleet_console/other/run_snapshot/list', 'run_snapshot/index', 'agent_fleet_console_run_snapshot:list', 2, 1, 1, 0);
SET @menu_run_snapshot = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_snapshot, '新增', NULL, NULL, 'agent_fleet_console_run_snapshot:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_snapshot, '修改', NULL, NULL, 'agent_fleet_console_run_snapshot:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_run_snapshot, '删除', NULL, NULL, 'agent_fleet_console_run_snapshot:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_run_snapshot, 0);

-- Agent Fleet Console 多智能体编排控制台 / 客户管理 / 模型供应商（model_provider）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '模型供应商', '/agent_fleet_console/customer/model_provider/list', 'model_provider/index', 'agent_fleet_console_model_provider:list', 2, 1, 1, 0);
SET @menu_model_provider = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_provider, '新增', NULL, NULL, 'agent_fleet_console_model_provider:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_provider, '修改', NULL, NULL, 'agent_fleet_console_model_provider:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_provider, '删除', NULL, NULL, 'agent_fleet_console_model_provider:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_model_provider, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 模型端点（model_endpoint）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '模型端点', '/agent_fleet_console/other/model_endpoint/list', 'model_endpoint/index', 'agent_fleet_console_model_endpoint:list', 2, 1, 1, 0);
SET @menu_model_endpoint = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_endpoint, '新增', NULL, NULL, 'agent_fleet_console_model_endpoint:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_endpoint, '修改', NULL, NULL, 'agent_fleet_console_model_endpoint:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_endpoint, '删除', NULL, NULL, 'agent_fleet_console_model_endpoint:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_model_endpoint, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 路由规则（model_route）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '路由规则', '/agent_fleet_console/other/model_route/list', 'model_route/index', 'agent_fleet_console_model_route:list', 2, 1, 1, 0);
SET @menu_model_route = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_route, '新增', NULL, NULL, 'agent_fleet_console_model_route:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_route, '修改', NULL, NULL, 'agent_fleet_console_model_route:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_route, '删除', NULL, NULL, 'agent_fleet_console_model_route:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_model_route, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 用量统计（model_usage）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '用量统计', '/agent_fleet_console/other/model_usage/list', 'model_usage/index', 'agent_fleet_console_model_usage:list', 2, 1, 1, 0);
SET @menu_model_usage = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_usage, '新增', NULL, NULL, 'agent_fleet_console_model_usage:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_usage, '修改', NULL, NULL, 'agent_fleet_console_model_usage:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_model_usage, '删除', NULL, NULL, 'agent_fleet_console_model_usage:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_model_usage, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 工具注册表（tool_registry）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '工具注册表', '/agent_fleet_console/other/tool_registry/list', 'tool_registry/index', 'agent_fleet_console_tool_registry:list', 2, 1, 1, 0);
SET @menu_tool_registry = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_registry, '新增', NULL, NULL, 'agent_fleet_console_tool_registry:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_registry, '修改', NULL, NULL, 'agent_fleet_console_tool_registry:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_registry, '删除', NULL, NULL, 'agent_fleet_console_tool_registry:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_tool_registry, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 工具权限（tool_permission）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '工具权限', '/agent_fleet_console/other/tool_permission/list', 'tool_permission/index', 'agent_fleet_console_tool_permission:list', 2, 1, 1, 0);
SET @menu_tool_permission = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_permission, '新增', NULL, NULL, 'agent_fleet_console_tool_permission:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_permission, '修改', NULL, NULL, 'agent_fleet_console_tool_permission:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_permission, '删除', NULL, NULL, 'agent_fleet_console_tool_permission:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_tool_permission, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 工具调用（tool_invocation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '工具调用', '/agent_fleet_console/other/tool_invocation/list', 'tool_invocation/index', 'agent_fleet_console_tool_invocation:list', 2, 1, 1, 0);
SET @menu_tool_invocation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_invocation, '新增', NULL, NULL, 'agent_fleet_console_tool_invocation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_invocation, '修改', NULL, NULL, 'agent_fleet_console_tool_invocation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tool_invocation, '删除', NULL, NULL, 'agent_fleet_console_tool_invocation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_tool_invocation, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / MCP服务器（mcp_server）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, 'MCP服务器', '/agent_fleet_console/other/mcp_server/list', 'mcp_server/index', 'agent_fleet_console_mcp_server:list', 2, 1, 1, 0);
SET @menu_mcp_server = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mcp_server, '新增', NULL, NULL, 'agent_fleet_console_mcp_server:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mcp_server, '修改', NULL, NULL, 'agent_fleet_console_mcp_server:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mcp_server, '删除', NULL, NULL, 'agent_fleet_console_mcp_server:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_mcp_server, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 工作流定义（workflow_definition）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流定义', '/agent_fleet_console/flow/workflow_definition/list', 'workflow_definition/index', 'agent_fleet_console_workflow_definition:list', 2, 1, 1, 0);
SET @menu_workflow_definition = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_definition, '新增', NULL, NULL, 'agent_fleet_console_workflow_definition:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_definition, '修改', NULL, NULL, 'agent_fleet_console_workflow_definition:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_definition, '删除', NULL, NULL, 'agent_fleet_console_workflow_definition:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_workflow_definition, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 工作流节点（workflow_node）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流节点', '/agent_fleet_console/flow/workflow_node/list', 'workflow_node/index', 'agent_fleet_console_workflow_node:list', 2, 1, 1, 0);
SET @menu_workflow_node = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_node, '新增', NULL, NULL, 'agent_fleet_console_workflow_node:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_node, '修改', NULL, NULL, 'agent_fleet_console_workflow_node:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_node, '删除', NULL, NULL, 'agent_fleet_console_workflow_node:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_workflow_node, 0);

-- Agent Fleet Console 多智能体编排控制台 / 流程管理 / 工作流运行（workflow_run）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流运行', '/agent_fleet_console/flow/workflow_run/list', 'workflow_run/index', 'agent_fleet_console_workflow_run:list', 2, 1, 1, 0);
SET @menu_workflow_run = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_run, '新增', NULL, NULL, 'agent_fleet_console_workflow_run:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_run, '修改', NULL, NULL, 'agent_fleet_console_workflow_run:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_workflow_run, '删除', NULL, NULL, 'agent_fleet_console_workflow_run:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_workflow_run, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 团队空间（team_space）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '团队空间', '/agent_fleet_console/other/team_space/list', 'team_space/index', 'agent_fleet_console_team_space:list', 2, 1, 1, 0);
SET @menu_team_space = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_space, '新增', NULL, NULL, 'agent_fleet_console_team_space:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_space, '修改', NULL, NULL, 'agent_fleet_console_team_space:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_space, '删除', NULL, NULL, 'agent_fleet_console_team_space:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_team_space, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 团队成员（team_member）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '团队成员', '/agent_fleet_console/other/team_member/list', 'team_member/index', 'agent_fleet_console_team_member:list', 2, 1, 1, 0);
SET @menu_team_member = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_member, '新增', NULL, NULL, 'agent_fleet_console_team_member:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_member, '修改', NULL, NULL, 'agent_fleet_console_team_member:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_member, '删除', NULL, NULL, 'agent_fleet_console_team_member:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_team_member, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 团队邀请（team_invitation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '团队邀请', '/agent_fleet_console/other/team_invitation/list', 'team_invitation/index', 'agent_fleet_console_team_invitation:list', 2, 1, 1, 0);
SET @menu_team_invitation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_invitation, '新增', NULL, NULL, 'agent_fleet_console_team_invitation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_invitation, '修改', NULL, NULL, 'agent_fleet_console_team_invitation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_team_invitation, '删除', NULL, NULL, 'agent_fleet_console_team_invitation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_team_invitation, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 运营指标日报（af_metric_daily）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '运营指标日报', '/agent_fleet_console/other/af_metric_daily/list', 'af_metric_daily/index', 'agent_fleet_console_af_metric_daily:list', 2, 1, 1, 0);
SET @menu_af_metric_daily = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_metric_daily, '新增', NULL, NULL, 'agent_fleet_console_af_metric_daily:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_metric_daily, '修改', NULL, NULL, 'agent_fleet_console_af_metric_daily:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_metric_daily, '删除', NULL, NULL, 'agent_fleet_console_af_metric_daily:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_af_metric_daily, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 告警规则（af_alert_rule）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '告警规则', '/agent_fleet_console/other/af_alert_rule/list', 'af_alert_rule/index', 'agent_fleet_console_af_alert_rule:list', 2, 1, 1, 0);
SET @menu_af_alert_rule = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_alert_rule, '新增', NULL, NULL, 'agent_fleet_console_af_alert_rule:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_alert_rule, '修改', NULL, NULL, 'agent_fleet_console_af_alert_rule:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_af_alert_rule, '删除', NULL, NULL, 'agent_fleet_console_af_alert_rule:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_af_alert_rule, 0);

-- Agent Fleet Console 多智能体编排控制台 / 系统管理 / 审计日志（audit_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '审计日志', '/agent_fleet_console/system/audit_log/list', 'audit_log/index', 'agent_fleet_console_audit_log:list', 2, 1, 1, 0);
SET @menu_audit_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_log, '新增', NULL, NULL, 'agent_fleet_console_audit_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_log, '修改', NULL, NULL, 'agent_fleet_console_audit_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_log, '删除', NULL, NULL, 'agent_fleet_console_audit_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_audit_log, 0);

-- Agent Fleet Console 多智能体编排控制台 / 其他 / 合规检查（compliance_check）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合规检查', '/agent_fleet_console/other/compliance_check/list', 'compliance_check/index', 'agent_fleet_console_compliance_check:list', 2, 1, 1, 0);
SET @menu_compliance_check = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_compliance_check, '新增', NULL, NULL, 'agent_fleet_console_compliance_check:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_compliance_check, '修改', NULL, NULL, 'agent_fleet_console_compliance_check:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_compliance_check, '删除', NULL, NULL, 'agent_fleet_console_compliance_check:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_compliance_check, 0);

COMMIT;
