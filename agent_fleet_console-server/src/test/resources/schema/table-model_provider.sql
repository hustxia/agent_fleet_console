-- 模型供应商 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS model_provider (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  provider_code varchar(64) DEFAULT NULL COMMENT '供应商编码',
  provider_name varchar(128) DEFAULT NULL COMMENT '供应商名称',
  provider_type varchar(32) DEFAULT NULL COMMENT '供应商类型',
  api_base varchar(256) DEFAULT NULL COMMENT '接口地址',
  status tinyint DEFAULT NULL COMMENT '状态',
  priority int DEFAULT NULL COMMENT '优先级',
  remark varchar(256) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
