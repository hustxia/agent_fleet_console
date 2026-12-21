-- 智能体舰队 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS agent_fleet (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  fleet_code varchar(64) DEFAULT NULL COMMENT '舰队编码',
  fleet_name varchar(128) DEFAULT NULL COMMENT '舰队名称',
  owner varchar(64) DEFAULT NULL COMMENT '负责人',
  description varchar(512) DEFAULT NULL COMMENT '舰队描述',
  status tinyint DEFAULT NULL COMMENT '状态',
  agent_count int DEFAULT NULL COMMENT '成员数',
  budget_limit decimal(12,2) DEFAULT NULL COMMENT '预算上限',
  timezone varchar(32) DEFAULT NULL COMMENT '时区',
  established_at datetime DEFAULT NULL COMMENT '创建时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
