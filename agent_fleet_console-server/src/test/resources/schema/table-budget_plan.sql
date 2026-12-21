-- 预算计划 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS budget_plan (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  plan_code varchar(64) DEFAULT NULL COMMENT '计划编码',
  plan_name varchar(128) DEFAULT NULL COMMENT '计划名称',
  fleet_id bigint DEFAULT NULL COMMENT '所属舰队',
  period_type varchar(32) DEFAULT NULL COMMENT '周期类型',
  total_amount decimal(12,2) DEFAULT NULL COMMENT '预算总额',
  used_amount decimal(12,2) DEFAULT NULL COMMENT '已用金额',
  currency varchar(16) DEFAULT NULL COMMENT '币种',
  status tinyint DEFAULT NULL COMMENT '状态',
  start_date date DEFAULT NULL COMMENT '开始日期',
  end_date date DEFAULT NULL COMMENT '结束日期',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
