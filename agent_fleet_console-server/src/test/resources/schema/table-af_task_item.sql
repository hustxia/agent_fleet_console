-- 任务项 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS af_task_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  board_id bigint DEFAULT NULL COMMENT '所属看板',
  task_code varchar(64) DEFAULT NULL COMMENT '任务编码',
  title varchar(256) DEFAULT NULL COMMENT '任务标题',
  description text DEFAULT NULL COMMENT '任务详情',
  task_type varchar(32) DEFAULT NULL COMMENT '任务类型',
  priority int DEFAULT NULL COMMENT '优先级',
  status tinyint DEFAULT NULL COMMENT '状态',
  assignee_id bigint DEFAULT NULL COMMENT '执行智能体',
  progress int DEFAULT NULL COMMENT '进度百分比',
  estimate_hours decimal(8,2) DEFAULT NULL COMMENT '预估工时',
  actual_hours decimal(8,2) DEFAULT NULL COMMENT '实际工时',
  due_at datetime DEFAULT NULL COMMENT '截止时间',
  completed_at datetime DEFAULT NULL COMMENT '完成时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
