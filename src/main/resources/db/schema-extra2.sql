-- =============================================
-- 增量变更：作品成果/作用字段 + 个人信息教育字段
-- 纯新增列，不改动已有列和数据
-- =============================================

-- 作品：成果、我在其中发挥的作用
ALTER TABLE project ADD COLUMN IF NOT EXISTS achievement TEXT;
ALTER TABLE project ADD COLUMN IF NOT EXISTS contribution TEXT;

-- 个人信息：学校、教育情况
ALTER TABLE profile ADD COLUMN IF NOT EXISTS school VARCHAR(200);
ALTER TABLE profile ADD COLUMN IF NOT EXISTS education VARCHAR(200);
