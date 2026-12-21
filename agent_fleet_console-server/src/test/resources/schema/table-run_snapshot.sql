-- 运行快照 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS run_snapshot (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  session_id bigint DEFAULT NULL COMMENT '运行会话',
  snapshot_name varchar(128) DEFAULT NULL COMMENT '快照名称',
  snapshot_type varchar(32) DEFAULT NULL COMMENT '快照类型',
  content text DEFAULT NULL COMMENT '快照内容',
  size_bytes int DEFAULT NULL COMMENT '大小字节',
  created_at datetime DEFAULT NULL COMMENT '创建时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
