-- 成本记录 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS cost_record (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  member_id bigint DEFAULT NULL COMMENT '智能体成员',
  task_id bigint DEFAULT NULL COMMENT '关联任务',
  model_id bigint DEFAULT NULL COMMENT '模型端点',
  cost_type varchar(32) DEFAULT NULL COMMENT '成本类型',
  input_tokens int DEFAULT NULL COMMENT '输入令牌',
  output_tokens int DEFAULT NULL COMMENT '输出令牌',
  unit_price decimal(10,4) DEFAULT NULL COMMENT '单价',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  cost_at datetime DEFAULT NULL COMMENT '发生时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
