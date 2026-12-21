-- 能力声明 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS agent_capability (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  member_id bigint DEFAULT NULL COMMENT '智能体成员',
  capability_code varchar(64) DEFAULT NULL COMMENT '能力编码',
  capability_name varchar(128) DEFAULT NULL COMMENT '能力名称',
  capability_type varchar(32) DEFAULT NULL COMMENT '能力类型',
  description varchar(512) DEFAULT NULL COMMENT '能力描述',
  level int DEFAULT NULL COMMENT '能力等级',
  enabled tinyint DEFAULT NULL COMMENT '是否启用',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
