-- 预算流水 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS budget_ledger (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  plan_id bigint DEFAULT NULL COMMENT '预算计划',
  txn_type varchar(32) DEFAULT NULL COMMENT '流水类型',
  txn_no varchar(64) DEFAULT NULL COMMENT '流水号',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  balance_after decimal(12,2) DEFAULT NULL COMMENT '变动后余额',
  member_id bigint DEFAULT NULL COMMENT '关联智能体',
  task_id bigint DEFAULT NULL COMMENT '关联任务',
  remark varchar(256) DEFAULT NULL COMMENT '备注',
  txn_at datetime DEFAULT NULL COMMENT '交易时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
