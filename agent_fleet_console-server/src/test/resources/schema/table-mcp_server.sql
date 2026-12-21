-- MCP服务器 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS mcp_server (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  server_code varchar(64) DEFAULT NULL COMMENT '服务器编码',
  server_name varchar(128) DEFAULT NULL COMMENT '服务器名称',
  server_url varchar(256) DEFAULT NULL COMMENT '服务地址',
  transport_type varchar(32) DEFAULT NULL COMMENT '传输类型',
  tool_count int DEFAULT NULL COMMENT '工具数量',
  status tinyint DEFAULT NULL COMMENT '状态',
  health_status varchar(32) DEFAULT NULL COMMENT '健康状态',
  last_check_at datetime DEFAULT NULL COMMENT '最后检查时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
