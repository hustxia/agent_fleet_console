-- 运行会话 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS run_session (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  session_no varchar(64) DEFAULT NULL COMMENT '会话编号',
  member_id bigint DEFAULT NULL COMMENT '智能体成员',
  task_id bigint DEFAULT NULL COMMENT '关联任务',
  runtime_type varchar(32) DEFAULT NULL COMMENT '运行环境类型',
  status tinyint DEFAULT NULL COMMENT '状态',
  start_at datetime DEFAULT NULL COMMENT '开始时间',
  end_at datetime DEFAULT NULL COMMENT '结束时间',
  duration_sec int DEFAULT NULL COMMENT '持续秒数',
  error_count int DEFAULT NULL COMMENT '错误数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
