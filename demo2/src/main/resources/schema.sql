drop table if exists sys_user;
create table sys_user (
  id  BIGINT auto_increment primary key comment 'id',
    username varchar(50) not null comment '用户名',
    gender tinyint default 0 comment '性别 0-未知 1-男 2-女',
    createtime datetime default current_timestamp comment '创建时间',
    updatetime datetime default current_timestamp on update current_timestamp comment '更新时间'

) comment '用户表';