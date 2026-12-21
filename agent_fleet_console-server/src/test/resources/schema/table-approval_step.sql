-- 审批步骤 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS approval_step (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  request_id bigint DEFAULT NULL COMMENT '审批请求',
  step_no int DEFAULT NULL COMMENT '步骤序号',
  step_name varchar(128) DEFAULT NULL COMMENT '步骤名称',
  approver varchar(64) DEFAULT NULL COMMENT '审批人',
  action varchar(32) DEFAULT NULL COMMENT '审批动作',
  comment varchar(512) DEFAULT NULL COMMENT '审批意见',
  status tinyint DEFAULT NULL COMMENT '状态',
  acted_at datetime DEFAULT NULL COMMENT '处理时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
