-- 审批请求 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS approval_request (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  request_no varchar(64) DEFAULT NULL COMMENT '请求编号',
  flow_id bigint DEFAULT NULL COMMENT '审批流程',
  title varchar(256) DEFAULT NULL COMMENT '请求标题',
  applicant varchar(64) DEFAULT NULL COMMENT '申请人',
  amount decimal(12,2) DEFAULT NULL COMMENT '申请金额',
  status tinyint DEFAULT NULL COMMENT '状态',
  current_node varchar(64) DEFAULT NULL COMMENT '当前节点',
  submitted_at datetime DEFAULT NULL COMMENT '提交时间',
  finished_at datetime DEFAULT NULL COMMENT '完成时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
