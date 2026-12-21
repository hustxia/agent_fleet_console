-- 成本告警 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS cost_alert (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  plan_id bigint DEFAULT NULL COMMENT '预算计划',
  alert_type varchar(32) DEFAULT NULL COMMENT '告警类型',
  threshold decimal(12,2) DEFAULT NULL COMMENT '阈值',
  current_value decimal(12,2) DEFAULT NULL COMMENT '当前值',
  alert_level varchar(16) DEFAULT NULL COMMENT '告警级别',
  status tinyint DEFAULT NULL COMMENT '状态',
  triggered_at datetime DEFAULT NULL COMMENT '触发时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
