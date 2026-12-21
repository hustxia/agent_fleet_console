CREATE DATABASE IF NOT EXISTS `agent_fleet_console` DEFAULT CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS `agent_fleet` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `fleet_code` varchar(64) NULL COMMENT '舰队编码',
  `fleet_name` varchar(128) NULL COMMENT '舰队名称',
  `owner` varchar(64) NULL COMMENT '负责人',
  `description` varchar(512) NULL COMMENT '舰队描述',
  `status` tinyint NULL COMMENT '状态',
  `agent_count` int NULL COMMENT '成员数',
  `budget_limit` decimal(12,2) NULL COMMENT '预算上限',
  `timezone` varchar(32) NULL COMMENT '时区',
  `established_at` datetime NULL COMMENT '创建时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体舰队';

CREATE TABLE IF NOT EXISTS `agent_member` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `fleet_id` bigint NULL COMMENT '所属舰队',
  `agent_code` varchar(64) NULL COMMENT '智能体编码',
  `agent_name` varchar(128) NULL COMMENT '智能体名称',
  `agent_type` varchar(32) NULL COMMENT '智能体类型',
  `role_id` bigint NULL COMMENT '角色',
  `model_id` bigint NULL COMMENT '主模型',
  `status` tinyint NULL COMMENT '状态',
  `hourly_rate` decimal(10,2) NULL COMMENT '小时费率',
  `max_tokens` int NULL COMMENT '最大令牌数',
  `last_active_at` datetime NULL COMMENT '最后活跃时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体成员';

CREATE TABLE IF NOT EXISTS `agent_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `role_code` varchar(64) NULL COMMENT '角色编码',
  `role_name` varchar(128) NULL COMMENT '角色名称',
  `role_type` varchar(32) NULL COMMENT '角色类型',
  `responsibility` varchar(512) NULL COMMENT '职责说明',
  `permission_scope` varchar(256) NULL COMMENT '权限范围',
  `status` tinyint NULL COMMENT '状态',
  `priority` int NULL COMMENT '优先级',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体角色';

CREATE TABLE IF NOT EXISTS `agent_capability` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `member_id` bigint NULL COMMENT '智能体成员',
  `capability_code` varchar(64) NULL COMMENT '能力编码',
  `capability_name` varchar(128) NULL COMMENT '能力名称',
  `capability_type` varchar(32) NULL COMMENT '能力类型',
  `description` varchar(512) NULL COMMENT '能力描述',
  `level` int NULL COMMENT '能力等级',
  `enabled` tinyint NULL COMMENT '是否启用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='能力声明';

CREATE TABLE IF NOT EXISTS `task_board` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `board_code` varchar(64) NULL COMMENT '看板编码',
  `board_name` varchar(128) NULL COMMENT '看板名称',
  `fleet_id` bigint NULL COMMENT '所属舰队',
  `description` varchar(512) NULL COMMENT '看板描述',
  `status` tinyint NULL COMMENT '状态',
  `task_count` int NULL COMMENT '任务数',
  `owner` varchar(64) NULL COMMENT '负责人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务看板';

CREATE TABLE IF NOT EXISTS `af_task_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `board_id` bigint NULL COMMENT '所属看板',
  `task_code` varchar(64) NULL COMMENT '任务编码',
  `title` varchar(256) NULL COMMENT '任务标题',
  `description` text NULL COMMENT '任务详情',
  `task_type` varchar(32) NULL COMMENT '任务类型',
  `priority` int NULL COMMENT '优先级',
  `status` tinyint NULL COMMENT '状态',
  `assignee_id` bigint NULL COMMENT '执行智能体',
  `progress` int NULL COMMENT '进度百分比',
  `estimate_hours` decimal(8,2) NULL COMMENT '预估工时',
  `actual_hours` decimal(8,2) NULL COMMENT '实际工时',
  `due_at` datetime NULL COMMENT '截止时间',
  `completed_at` datetime NULL COMMENT '完成时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务项';

CREATE TABLE IF NOT EXISTS `task_dependency` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `task_id` bigint NULL COMMENT '当前任务',
  `depends_on_id` bigint NULL COMMENT '依赖任务',
  `dep_type` varchar(32) NULL COMMENT '依赖类型',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务依赖';

CREATE TABLE IF NOT EXISTS `task_assignment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `task_id` bigint NULL COMMENT '任务',
  `member_id` bigint NULL COMMENT '智能体成员',
  `assign_type` varchar(32) NULL COMMENT '分派方式',
  `status` tinyint NULL COMMENT '状态',
  `assigned_at` datetime NULL COMMENT '分派时间',
  `accept_at` datetime NULL COMMENT '接受时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务分派';

CREATE TABLE IF NOT EXISTS `task_checkpoint` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `task_id` bigint NULL COMMENT '任务',
  `checkpoint_name` varchar(128) NULL COMMENT '检查点名称',
  `checkpoint_type` varchar(32) NULL COMMENT '检查点类型',
  `status` tinyint NULL COMMENT '状态',
  `result` varchar(512) NULL COMMENT '检查结果',
  `checked_at` datetime NULL COMMENT '检查时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务检查点';

CREATE TABLE IF NOT EXISTS `budget_plan` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `plan_code` varchar(64) NULL COMMENT '计划编码',
  `plan_name` varchar(128) NULL COMMENT '计划名称',
  `fleet_id` bigint NULL COMMENT '所属舰队',
  `period_type` varchar(32) NULL COMMENT '周期类型',
  `total_amount` decimal(12,2) NULL COMMENT '预算总额',
  `used_amount` decimal(12,2) NULL COMMENT '已用金额',
  `currency` varchar(16) NULL COMMENT '币种',
  `status` tinyint NULL COMMENT '状态',
  `start_date` date NULL COMMENT '开始日期',
  `end_date` date NULL COMMENT '结束日期',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预算计划';

CREATE TABLE IF NOT EXISTS `budget_ledger` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `plan_id` bigint NULL COMMENT '预算计划',
  `txn_type` varchar(32) NULL COMMENT '流水类型',
  `txn_no` varchar(64) NULL COMMENT '流水号',
  `amount` decimal(12,2) NULL COMMENT '金额',
  `balance_after` decimal(12,2) NULL COMMENT '变动后余额',
  `member_id` bigint NULL COMMENT '关联智能体',
  `task_id` bigint NULL COMMENT '关联任务',
  `remark` varchar(256) NULL COMMENT '备注',
  `txn_at` datetime NULL COMMENT '交易时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预算流水';

CREATE TABLE IF NOT EXISTS `cost_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `member_id` bigint NULL COMMENT '智能体成员',
  `task_id` bigint NULL COMMENT '关联任务',
  `model_id` bigint NULL COMMENT '模型端点',
  `cost_type` varchar(32) NULL COMMENT '成本类型',
  `input_tokens` int NULL COMMENT '输入令牌',
  `output_tokens` int NULL COMMENT '输出令牌',
  `unit_price` decimal(10,4) NULL COMMENT '单价',
  `amount` decimal(12,2) NULL COMMENT '金额',
  `cost_at` datetime NULL COMMENT '发生时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成本记录';

CREATE TABLE IF NOT EXISTS `cost_alert` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `plan_id` bigint NULL COMMENT '预算计划',
  `alert_type` varchar(32) NULL COMMENT '告警类型',
  `threshold` decimal(12,2) NULL COMMENT '阈值',
  `current_value` decimal(12,2) NULL COMMENT '当前值',
  `alert_level` varchar(16) NULL COMMENT '告警级别',
  `status` tinyint NULL COMMENT '状态',
  `triggered_at` datetime NULL COMMENT '触发时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成本告警';

CREATE TABLE IF NOT EXISTS `approval_flow` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_code` varchar(64) NULL COMMENT '流程编码',
  `flow_name` varchar(128) NULL COMMENT '流程名称',
  `flow_type` varchar(32) NULL COMMENT '流程类型',
  `description` varchar(512) NULL COMMENT '流程说明',
  `status` tinyint NULL COMMENT '状态',
  `node_count` int NULL COMMENT '节点数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批流程';

CREATE TABLE IF NOT EXISTS `approval_request` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `request_no` varchar(64) NULL COMMENT '请求编号',
  `flow_id` bigint NULL COMMENT '审批流程',
  `title` varchar(256) NULL COMMENT '请求标题',
  `applicant` varchar(64) NULL COMMENT '申请人',
  `amount` decimal(12,2) NULL COMMENT '申请金额',
  `status` tinyint NULL COMMENT '状态',
  `current_node` varchar(64) NULL COMMENT '当前节点',
  `submitted_at` datetime NULL COMMENT '提交时间',
  `finished_at` datetime NULL COMMENT '完成时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批请求';

CREATE TABLE IF NOT EXISTS `approval_step` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `request_id` bigint NULL COMMENT '审批请求',
  `step_no` int NULL COMMENT '步骤序号',
  `step_name` varchar(128) NULL COMMENT '步骤名称',
  `approver` varchar(64) NULL COMMENT '审批人',
  `action` varchar(32) NULL COMMENT '审批动作',
  `comment` varchar(512) NULL COMMENT '审批意见',
  `status` tinyint NULL COMMENT '状态',
  `acted_at` datetime NULL COMMENT '处理时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批步骤';

CREATE TABLE IF NOT EXISTS `approval_decision` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `request_id` bigint NULL COMMENT '审批请求',
  `step_id` bigint NULL COMMENT '审批步骤',
  `decision` varchar(32) NULL COMMENT '决策结果',
  `reason` varchar(512) NULL COMMENT '决策理由',
  `decided_by` varchar(64) NULL COMMENT '决策人',
  `decided_at` datetime NULL COMMENT '决策时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批决策';

CREATE TABLE IF NOT EXISTS `run_session` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `session_no` varchar(64) NULL COMMENT '会话编号',
  `member_id` bigint NULL COMMENT '智能体成员',
  `task_id` bigint NULL COMMENT '关联任务',
  `runtime_type` varchar(32) NULL COMMENT '运行环境类型',
  `status` tinyint NULL COMMENT '状态',
  `start_at` datetime NULL COMMENT '开始时间',
  `end_at` datetime NULL COMMENT '结束时间',
  `duration_sec` int NULL COMMENT '持续秒数',
  `error_count` int NULL COMMENT '错误数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运行会话';

CREATE TABLE IF NOT EXISTS `run_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `session_id` bigint NULL COMMENT '运行会话',
  `log_level` varchar(16) NULL COMMENT '日志级别',
  `log_type` varchar(32) NULL COMMENT '日志类型',
  `message` text NULL COMMENT '日志内容',
  `source` varchar(64) NULL COMMENT '来源',
  `logged_at` datetime NULL COMMENT '记录时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运行日志';

CREATE TABLE IF NOT EXISTS `run_trace` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `session_id` bigint NULL COMMENT '运行会话',
  `trace_no` varchar(64) NULL COMMENT '轨迹编号',
  `span_name` varchar(128) NULL COMMENT '跨度名称',
  `span_type` varchar(32) NULL COMMENT '跨度类型',
  `parent_span` varchar(64) NULL COMMENT '父跨度',
  `duration_ms` int NULL COMMENT '耗时毫秒',
  `status` tinyint NULL COMMENT '状态',
  `started_at` datetime NULL COMMENT '开始时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='执行轨迹';

CREATE TABLE IF NOT EXISTS `run_snapshot` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `session_id` bigint NULL COMMENT '运行会话',
  `snapshot_name` varchar(128) NULL COMMENT '快照名称',
  `snapshot_type` varchar(32) NULL COMMENT '快照类型',
  `content` text NULL COMMENT '快照内容',
  `size_bytes` int NULL COMMENT '大小字节',
  `created_at` datetime NULL COMMENT '创建时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运行快照';

CREATE TABLE IF NOT EXISTS `model_provider` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `provider_code` varchar(64) NULL COMMENT '供应商编码',
  `provider_name` varchar(128) NULL COMMENT '供应商名称',
  `provider_type` varchar(32) NULL COMMENT '供应商类型',
  `api_base` varchar(256) NULL COMMENT '接口地址',
  `status` tinyint NULL COMMENT '状态',
  `priority` int NULL COMMENT '优先级',
  `remark` varchar(256) NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模型供应商';

CREATE TABLE IF NOT EXISTS `model_endpoint` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `provider_id` bigint NULL COMMENT '所属供应商',
  `endpoint_code` varchar(64) NULL COMMENT '端点编码',
  `model_name` varchar(128) NULL COMMENT '模型名称',
  `model_type` varchar(32) NULL COMMENT '模型类型',
  `context_window` int NULL COMMENT '上下文长度',
  `max_tokens` int NULL COMMENT '最大输出',
  `price_input` decimal(10,4) NULL COMMENT '输入单价',
  `price_output` decimal(10,4) NULL COMMENT '输出单价',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模型端点';

CREATE TABLE IF NOT EXISTS `model_route` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `route_code` varchar(64) NULL COMMENT '路由编码',
  `route_name` varchar(128) NULL COMMENT '路由名称',
  `match_type` varchar(32) NULL COMMENT '匹配类型',
  `match_value` varchar(128) NULL COMMENT '匹配值',
  `primary_endpoint` bigint NULL COMMENT '主端点',
  `fallback_endpoint` bigint NULL COMMENT '备用端点',
  `strategy` varchar(32) NULL COMMENT '路由策略',
  `status` tinyint NULL COMMENT '状态',
  `priority` int NULL COMMENT '优先级',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='路由规则';

CREATE TABLE IF NOT EXISTS `model_usage` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `endpoint_id` bigint NULL COMMENT '模型端点',
  `member_id` bigint NULL COMMENT '智能体成员',
  `request_count` int NULL COMMENT '请求次数',
  `input_tokens` bigint NULL COMMENT '输入令牌',
  `output_tokens` bigint NULL COMMENT '输出令牌',
  `total_cost` decimal(12,2) NULL COMMENT '总费用',
  `stat_date` date NULL COMMENT '统计日期',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用量统计';

CREATE TABLE IF NOT EXISTS `tool_registry` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `tool_code` varchar(64) NULL COMMENT '工具编码',
  `tool_name` varchar(128) NULL COMMENT '工具名称',
  `tool_type` varchar(32) NULL COMMENT '工具类型',
  `description` varchar(512) NULL COMMENT '工具描述',
  `endpoint` varchar(256) NULL COMMENT '调用地址',
  `auth_type` varchar(32) NULL COMMENT '鉴权方式',
  `status` tinyint NULL COMMENT '状态',
  `version` varchar(32) NULL COMMENT '版本',
  `owner` varchar(64) NULL COMMENT '维护人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工具注册表';

CREATE TABLE IF NOT EXISTS `tool_permission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `tool_id` bigint NULL COMMENT '工具',
  `role_id` bigint NULL COMMENT '角色',
  `member_id` bigint NULL COMMENT '智能体成员',
  `permission_type` varchar(32) NULL COMMENT '权限类型',
  `status` tinyint NULL COMMENT '状态',
  `granted_at` datetime NULL COMMENT '授权时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工具权限';

CREATE TABLE IF NOT EXISTS `tool_invocation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `tool_id` bigint NULL COMMENT '工具',
  `member_id` bigint NULL COMMENT '智能体成员',
  `task_id` bigint NULL COMMENT '关联任务',
  `session_id` bigint NULL COMMENT '运行会话',
  `params` text NULL COMMENT '调用参数',
  `result_status` tinyint NULL COMMENT '调用结果',
  `duration_ms` int NULL COMMENT '耗时毫秒',
  `invoked_at` datetime NULL COMMENT '调用时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工具调用';

CREATE TABLE IF NOT EXISTS `mcp_server` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `server_code` varchar(64) NULL COMMENT '服务器编码',
  `server_name` varchar(128) NULL COMMENT '服务器名称',
  `server_url` varchar(256) NULL COMMENT '服务地址',
  `transport_type` varchar(32) NULL COMMENT '传输类型',
  `tool_count` int NULL COMMENT '工具数量',
  `status` tinyint NULL COMMENT '状态',
  `health_status` varchar(32) NULL COMMENT '健康状态',
  `last_check_at` datetime NULL COMMENT '最后检查时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='MCP服务器';

CREATE TABLE IF NOT EXISTS `workflow_definition` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_code` varchar(64) NULL COMMENT '流程编码',
  `flow_name` varchar(128) NULL COMMENT '流程名称',
  `fleet_id` bigint NULL COMMENT '所属舰队',
  `description` varchar(512) NULL COMMENT '流程说明',
  `status` tinyint NULL COMMENT '状态',
  `node_count` int NULL COMMENT '节点数',
  `version` varchar(32) NULL COMMENT '版本',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流定义';

CREATE TABLE IF NOT EXISTS `workflow_node` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_id` bigint NULL COMMENT '所属流程',
  `node_code` varchar(64) NULL COMMENT '节点编码',
  `node_name` varchar(128) NULL COMMENT '节点名称',
  `node_type` varchar(32) NULL COMMENT '节点类型',
  `member_id` bigint NULL COMMENT '执行智能体',
  `config_json` text NULL COMMENT '节点配置',
  `status` tinyint NULL COMMENT '状态',
  `sort_order` int NULL COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流节点';

CREATE TABLE IF NOT EXISTS `workflow_run` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_id` bigint NULL COMMENT '工作流',
  `run_no` varchar(64) NULL COMMENT '运行编号',
  `status` tinyint NULL COMMENT '状态',
  `trigger_type` varchar(32) NULL COMMENT '触发方式',
  `start_at` datetime NULL COMMENT '开始时间',
  `end_at` datetime NULL COMMENT '结束时间',
  `duration_sec` int NULL COMMENT '持续秒数',
  `error_message` varchar(512) NULL COMMENT '错误信息',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流运行';

CREATE TABLE IF NOT EXISTS `team_space` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `space_code` varchar(64) NULL COMMENT '空间编码',
  `space_name` varchar(128) NULL COMMENT '空间名称',
  `owner` varchar(64) NULL COMMENT '空间负责人',
  `description` varchar(512) NULL COMMENT '空间描述',
  `status` tinyint NULL COMMENT '状态',
  `member_count` int NULL COMMENT '成员数',
  `quota_limit` decimal(12,2) NULL COMMENT '配额上限',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='团队空间';

CREATE TABLE IF NOT EXISTS `team_member` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `space_id` bigint NULL COMMENT '所属空间',
  `user_name` varchar(64) NULL COMMENT '用户名称',
  `user_type` varchar(32) NULL COMMENT '用户类型',
  `role` varchar(32) NULL COMMENT '角色',
  `status` tinyint NULL COMMENT '状态',
  `joined_at` datetime NULL COMMENT '加入时间',
  `last_login_at` datetime NULL COMMENT '最后登录时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='团队成员';

CREATE TABLE IF NOT EXISTS `team_invitation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `space_id` bigint NULL COMMENT '所属空间',
  `invite_code` varchar(64) NULL COMMENT '邀请码',
  `email` varchar(128) NULL COMMENT '邮箱',
  `role` varchar(32) NULL COMMENT '角色',
  `status` tinyint NULL COMMENT '状态',
  `expire_at` datetime NULL COMMENT '过期时间',
  `invited_at` datetime NULL COMMENT '邀请时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='团队邀请';

CREATE TABLE IF NOT EXISTS `af_metric_daily` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `stat_date` date NULL COMMENT '统计日期',
  `active_agents` int NULL COMMENT '活跃智能体',
  `task_created` int NULL COMMENT '创建任务',
  `task_completed` int NULL COMMENT '完成任务',
  `total_cost` decimal(12,2) NULL COMMENT '总成本',
  `call_count` int NULL COMMENT '调用次数',
  `success_rate` decimal(5,2) NULL COMMENT '成功率',
  `avg_duration` int NULL COMMENT '平均耗时',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运营指标日报';

CREATE TABLE IF NOT EXISTS `af_alert_rule` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_code` varchar(64) NULL COMMENT '规则编码',
  `rule_name` varchar(128) NULL COMMENT '规则名称',
  `metric_type` varchar(32) NULL COMMENT '指标类型',
  `operator` varchar(16) NULL COMMENT '比较符',
  `threshold` decimal(12,2) NULL COMMENT '阈值',
  `alert_level` varchar(16) NULL COMMENT '告警级别',
  `status` tinyint NULL COMMENT '状态',
  `channel` varchar(64) NULL COMMENT '通知渠道',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='告警规则';

CREATE TABLE IF NOT EXISTS `audit_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `log_type` varchar(32) NULL COMMENT '日志类型',
  `operator` varchar(64) NULL COMMENT '操作人',
  `target_type` varchar(64) NULL COMMENT '目标类型',
  `target_id` bigint NULL COMMENT '目标ID',
  `action` varchar(128) NULL COMMENT '操作动作',
  `detail` text NULL COMMENT '操作详情',
  `ip` varchar(64) NULL COMMENT 'IP地址',
  `status` tinyint NULL COMMENT '状态',
  `operated_at` datetime NULL COMMENT '操作时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审计日志';

CREATE TABLE IF NOT EXISTS `compliance_check` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `check_code` varchar(64) NULL COMMENT '检查编码',
  `check_name` varchar(128) NULL COMMENT '检查名称',
  `check_type` varchar(32) NULL COMMENT '检查类型',
  `target_type` varchar(64) NULL COMMENT '检查对象',
  `status` tinyint NULL COMMENT '状态',
  `risk_level` varchar(16) NULL COMMENT '风险等级',
  `finding` varchar(512) NULL COMMENT '发现的问题',
  `checked_at` datetime NULL COMMENT '检查时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='合规检查';
