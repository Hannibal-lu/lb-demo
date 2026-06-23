-- ============================================================
-- 【必手写】用户表 DDL —— 机试最常考的表结构，要能默写
-- ============================================================
-- 字段速记：id、username、real_name、phone、email、gender、status、deleted、create_time、update_time
-- 不要用
-- TIMESTAMP（2038年溢出），用 DATETIME！
-- ============================================================

DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    username    VARCHAR(50)  NOT NULL COMMENT '用户名',
    real_name   VARCHAR(50)  DEFAULT ''  COMMENT '真实姓名',
    phone       VARCHAR(20)  DEFAULT ''  COMMENT '手机号',
    email       VARCHAR(100) DEFAULT ''  COMMENT '邮箱',
    gender      TINYINT      DEFAULT 0   COMMENT '性别 0未知 1男 2女',
    status      TINYINT      DEFAULT 1   COMMENT '状态 0禁用 1启用',
    deleted     TINYINT      DEFAULT 0   COMMENT '逻辑删除 0未删 1已删',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '用户表';