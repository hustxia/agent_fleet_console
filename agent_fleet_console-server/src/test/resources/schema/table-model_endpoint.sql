-- 模型端点 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS model_endpoint (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  provider_id bigint DEFAULT NULL COMMENT '所属供应商',
  endpoint_code varchar(64) DEFAULT NULL COMMENT '端点编码',
  model_name varchar(128) DEFAULT NULL COMMENT '模型名称',
  model_type varchar(32) DEFAULT NULL COMMENT '模型类型',
  context_window int DEFAULT NULL COMMENT '上下文长度',
  max_tokens int DEFAULT NULL COMMENT '最大输出',
  price_input decimal(10,4) DEFAULT NULL COMMENT '输入单价',
  price_output decimal(10,4) DEFAULT NULL COMMENT '输出单价',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
