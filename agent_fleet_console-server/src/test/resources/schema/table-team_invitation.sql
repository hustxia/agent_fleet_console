-- 团队邀请 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS team_invitation (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  space_id bigint DEFAULT NULL COMMENT '所属空间',
  invite_code varchar(64) DEFAULT NULL COMMENT '邀请码',
  email varchar(128) DEFAULT NULL COMMENT '邮箱',
  role varchar(32) DEFAULT NULL COMMENT '角色',
  status tinyint DEFAULT NULL COMMENT '状态',
  expire_at datetime DEFAULT NULL COMMENT '过期时间',
  invited_at datetime DEFAULT NULL COMMENT '邀请时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
