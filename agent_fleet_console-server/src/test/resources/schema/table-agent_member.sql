-- 智能体成员 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS agent_member (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  fleet_id bigint DEFAULT NULL COMMENT '所属舰队',
  agent_code varchar(64) DEFAULT NULL COMMENT '智能体编码',
  agent_name varchar(128) DEFAULT NULL COMMENT '智能体名称',
  agent_type varchar(32) DEFAULT NULL COMMENT '智能体类型',
  role_id bigint DEFAULT NULL COMMENT '角色',
  model_id bigint DEFAULT NULL COMMENT '主模型',
  status tinyint DEFAULT NULL COMMENT '状态',
  hourly_rate decimal(10,2) DEFAULT NULL COMMENT '小时费率',
  max_tokens int DEFAULT NULL COMMENT '最大令牌数',
  last_active_at datetime DEFAULT NULL COMMENT '最后活跃时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
