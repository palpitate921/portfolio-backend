-- ============================================
-- 初始占位数据（可在后台修改）
-- 密码为 BCrypt 加密的 "admin123"
-- ============================================

-- 管理员账号（用户名 admin / 密码 admin123）
INSERT INTO sys_user (username, password)
SELECT 'admin', '$2a$10$JVpupRuPmMndKBSL6x3uXOYGXTb65zHozTnp0zL4R11gUxpzr6OSa'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'admin');

-- 个人信息占位
INSERT INTO profile (name, title, bio, email, github)
SELECT '张三', 'Java 全栈开发工程师',
       '你好，我是张三，一名热爱技术的全栈开发工程师。擅长 Java 后端与 Vue 前端开发，期待用技术创造有价值的作品。',
       'zhangsan@example.com', 'https://github.com/zhangsan'
WHERE NOT EXISTS (SELECT 1 FROM profile);

-- 示例作品（占位）
INSERT INTO project (title, summary, tech_stack, sort_order)
SELECT 'DPM 项目管理系统', '前后端分离的项目进度管理系统，实现项目、任务、版本的管理与进度跟踪。', 'Spring Boot, Vue 3, PostgreSQL', 1
WHERE NOT EXISTS (SELECT 1 FROM project WHERE title = 'DPM 项目管理系统');

INSERT INTO project (title, summary, tech_stack, sort_order)
SELECT '在线商城系统', '基于微服务架构的电商平台，包含商品、订单、支付等核心模块。', 'Spring Cloud, Redis, MySQL', 2
WHERE NOT EXISTS (SELECT 1 FROM project WHERE title = '在线商城系统');

-- 示例技能（占位）
INSERT INTO skill (name, category, sort_order)
SELECT 'Java', '后端开发', 1 WHERE NOT EXISTS (SELECT 1 FROM skill WHERE name = 'Java');
INSERT INTO skill (name, category, sort_order)
SELECT 'Spring Boot', '后端开发', 2 WHERE NOT EXISTS (SELECT 1 FROM skill WHERE name = 'Spring Boot');
INSERT INTO skill (name, category, sort_order)
SELECT 'PostgreSQL', '数据库', 3 WHERE NOT EXISTS (SELECT 1 FROM skill WHERE name = 'PostgreSQL');
INSERT INTO skill (name, category, sort_order)
SELECT 'Vue 3', '前端开发', 4 WHERE NOT EXISTS (SELECT 1 FROM skill WHERE name = 'Vue 3');
INSERT INTO skill (name, category, sort_order)
SELECT 'Element Plus', '前端开发', 5 WHERE NOT EXISTS (SELECT 1 FROM skill WHERE name = 'Element Plus');
