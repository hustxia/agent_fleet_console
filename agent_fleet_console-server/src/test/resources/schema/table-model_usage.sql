-- 用量统计 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS model_usage (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  endpoint_id bigint DEFAULT NULL COMMENT '模型端点',
  member_id bigint DEFAULT NULL COMMENT '智能体成员',
  request_count int DEFAULT NULL COMMENT '请求次数',
  input_tokens bigint DEFAULT NULL COMMENT '输入令牌',
  output_tokens bigint DEFAULT NULL COMMENT '输出令牌',
  total_cost decimal(12,2) DEFAULT NULL COMMENT '总费用',
  stat_date date DEFAULT NULL COMMENT '统计日期',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
