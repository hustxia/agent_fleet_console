-- 工作流节点 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS workflow_node (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  flow_id bigint DEFAULT NULL COMMENT '所属流程',
  node_code varchar(64) DEFAULT NULL COMMENT '节点编码',
  node_name varchar(128) DEFAULT NULL COMMENT '节点名称',
  node_type varchar(32) DEFAULT NULL COMMENT '节点类型',
  member_id bigint DEFAULT NULL COMMENT '执行智能体',
  config_json text DEFAULT NULL COMMENT '节点配置',
  status tinyint DEFAULT NULL COMMENT '状态',
  sort_order int DEFAULT NULL COMMENT '排序',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
