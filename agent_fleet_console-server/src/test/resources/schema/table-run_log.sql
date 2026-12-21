-- 运行日志 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS run_log (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  session_id bigint DEFAULT NULL COMMENT '运行会话',
  log_level varchar(16) DEFAULT NULL COMMENT '日志级别',
  log_type varchar(32) DEFAULT NULL COMMENT '日志类型',
  message text DEFAULT NULL COMMENT '日志内容',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  logged_at datetime DEFAULT NULL COMMENT '记录时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
