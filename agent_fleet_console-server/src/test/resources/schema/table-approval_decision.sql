-- 审批决策 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS approval_decision (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  request_id bigint DEFAULT NULL COMMENT '审批请求',
  step_id bigint DEFAULT NULL COMMENT '审批步骤',
  decision varchar(32) DEFAULT NULL COMMENT '决策结果',
  reason varchar(512) DEFAULT NULL COMMENT '决策理由',
  decided_by varchar(64) DEFAULT NULL COMMENT '决策人',
  decided_at datetime DEFAULT NULL COMMENT '决策时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
