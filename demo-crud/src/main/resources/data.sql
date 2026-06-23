-- ============================================================
-- 测试数据 —— 启动时自动执行，用于接口测试
-- ============================================================

INSERT INTO sys_user (username, real_name, phone, email, gender, status) VALUES
('zhangsan', '张三', '13800000001', 'zhangsan@test.com', 1, 1),
('lisi',     '李四', '13800000002', 'lisi@test.com',     1, 1),
('wangwu',   '王五', '13800000003', 'wangwu@test.com',   2, 0),
('zhaoliu',  '赵六', '13800000004', 'zhaoliu@test.com',  1, 1);
