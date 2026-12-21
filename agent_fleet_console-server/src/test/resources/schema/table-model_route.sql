-- 路由规则 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS model_route (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  route_code varchar(64) DEFAULT NULL COMMENT '路由编码',
  route_name varchar(128) DEFAULT NULL COMMENT '路由名称',
  match_type varchar(32) DEFAULT NULL COMMENT '匹配类型',
  match_value varchar(128) DEFAULT NULL COMMENT '匹配值',
  primary_endpoint bigint DEFAULT NULL COMMENT '主端点',
  fallback_endpoint bigint DEFAULT NULL COMMENT '备用端点',
  strategy varchar(32) DEFAULT NULL COMMENT '路由策略',
  status tinyint DEFAULT NULL COMMENT '状态',
  priority int DEFAULT NULL COMMENT '优先级',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
