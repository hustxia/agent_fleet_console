-- 合规检查 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS compliance_check (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  check_code varchar(64) DEFAULT NULL COMMENT '检查编码',
  check_name varchar(128) DEFAULT NULL COMMENT '检查名称',
  check_type varchar(32) DEFAULT NULL COMMENT '检查类型',
  target_type varchar(64) DEFAULT NULL COMMENT '检查对象',
  status tinyint DEFAULT NULL COMMENT '状态',
  risk_level varchar(16) DEFAULT NULL COMMENT '风险等级',
  finding varchar(512) DEFAULT NULL COMMENT '发现的问题',
  checked_at datetime DEFAULT NULL COMMENT '检查时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
