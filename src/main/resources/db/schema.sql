-- ============================================
-- DPM 个人作品集网站 - 数据库表结构
-- 说明：4 张新表，纯新增，不影响任何已有数据
-- ============================================

-- 1. 管理员账号表
CREATE TABLE IF NOT EXISTS sys_user (
    id          BIGSERIAL PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE sys_user IS '管理员账号';

-- 2. 个人信息表（单条记录）
CREATE TABLE IF NOT EXISTS profile (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    title       VARCHAR(200),
    bio         TEXT,
    avatar      VARCHAR(500),
    email       VARCHAR(200),
    phone       VARCHAR(50),
    github      VARCHAR(300),
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE profile IS '个人信息（单条记录）';

-- 3. 项目作品表（只含简介）
CREATE TABLE IF NOT EXISTS project (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(200) NOT NULL,
    summary     TEXT,
    tech_stack  VARCHAR(500),
    cover_image VARCHAR(500),
    sort_order  INT DEFAULT 0,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE project IS '项目作品';

-- 4. 技能表
CREATE TABLE IF NOT EXISTS skill (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    category    VARCHAR(100),
    sort_order  INT DEFAULT 0
);

COMMENT ON TABLE skill IS '技能';
