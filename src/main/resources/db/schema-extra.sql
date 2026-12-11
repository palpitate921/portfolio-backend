-- ============================================
-- 作品集网站 - 增量建表脚本（第二轮）
-- 说明：新增 2 张表，纯新增，不改动已有 4 张表
-- ============================================

-- 5. 项目/实习经历表
CREATE TABLE IF NOT EXISTS experience (
    id           BIGSERIAL PRIMARY KEY,
    type         VARCHAR(30)  DEFAULT '项目经历',
    title        VARCHAR(200) NOT NULL,
    role         VARCHAR(100),
    organization VARCHAR(200),
    start_date   VARCHAR(50),
    end_date     VARCHAR(50),
    description  TEXT,
    sort_order   INT DEFAULT 0,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE experience IS '项目/实习经历';

-- 6. 作品图片表（一个作品可有多张）
CREATE TABLE IF NOT EXISTS project_image (
    id         BIGSERIAL PRIMARY KEY,
    project_id BIGINT NOT NULL,
    image_url  VARCHAR(500) NOT NULL,
    sort_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_project_image_project FOREIGN KEY (project_id)
        REFERENCES project(id) ON DELETE CASCADE
);

COMMENT ON TABLE project_image IS '作品图片（一图多条记录）';
CREATE INDEX IF NOT EXISTS idx_project_image_project ON project_image(project_id);

-- 初始占位经历数据
INSERT INTO experience (type, title, role, organization, start_date, end_date, description, sort_order)
SELECT '实习经历', '后端开发实习生', '后端开发', '某科技有限公司', '2024.07', '2024.12',
       '参与公司核心业务系统的后端开发，负责接口设计与数据库优化。', 1
WHERE NOT EXISTS (SELECT 1 FROM experience WHERE title = '后端开发实习生');

INSERT INTO experience (type, title, role, organization, start_date, end_date, description, sort_order)
SELECT '项目经历', '个人作品集网站', '全栈开发', '个人项目', '2025.01', '至今',
       '基于 Spring Boot + Vue 3 开发的个人作品集网站，实现内容管理与前台展示。', 2
WHERE NOT EXISTS (SELECT 1 FROM experience WHERE title = '个人作品集网站');
