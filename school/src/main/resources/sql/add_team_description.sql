-- 为team表添加team_description字段
ALTER TABLE team ADD COLUMN team_description VARCHAR(200) COMMENT '小组描述' AFTER current_member_num;

-- 验证字段是否添加成功
DESCRIBE team;