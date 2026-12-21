-- 工具调用 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS tool_invocation (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  tool_id bigint DEFAULT NULL COMMENT '工具',
  member_id bigint DEFAULT NULL COMMENT '智能体成员',
  task_id bigint DEFAULT NULL COMMENT '关联任务',
  session_id bigint DEFAULT NULL COMMENT '运行会话',
  params text DEFAULT NULL COMMENT '调用参数',
  result_status tinyint DEFAULT NULL COMMENT '调用结果',
  duration_ms int DEFAULT NULL COMMENT '耗时毫秒',
  invoked_at datetime DEFAULT NULL COMMENT '调用时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
