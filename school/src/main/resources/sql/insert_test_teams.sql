-- 插入测试团队数据
-- 注意：请先确保对应的学生记录存在于student表中

-- 插入测试学生数据（如果不存在）
INSERT IGNORE INTO student (student_id, real_name, gender, grade, major, class, status) VALUES
('2023001', '张三', 1, '2023', '计算机科学与技术', '计科1班', 1),
('2023002', '李四', 2, '2023', '计算机科学与技术', '计科1班', 1),
('2023003', '王五', 1, '2023', '计算机科学与技术', '计科2班', 1),
('2023004', '赵六', 2, '2023', '软件工程', '软工1班', 1),
('2023005', '钱七', 1, '2023', '软件工程', '软工1班', 1),
('20010019', '测试学生1', 1, '2020', '计算机科学与技术', '计科1班', 1),
('20010020', '测试学生2', 2, '2020', '软件工程', '软工1班', 1);

-- 插入测试课程设计课题（必须先插入，因为team表可能引用cd_id）
INSERT IGNORE INTO course_design (cd_id, cd_name, cd_description, difficulty_level, max_student_num, create_admin_id, status) VALUES
(1, '校园管理系统开发', '开发一个完整的校园管理系统，包含学生管理、课程管理等功能', 2, 10, 1, 1),
(2, '移动应用开发', '开发一个移动端应用，支持Android和iOS平台', 2, 8, 1, 1),
(3, '数据分析平台', '构建数据分析和可视化平台，支持多种数据源', 3, 6, 1, 1),
(5, '人工智能应用', '开发AI相关应用，如图像识别、自然语言处理等', 3, 5, 1, 1),
(12, '系统架构设计', '设计大型系统架构，包含微服务、分布式等技术', 3, 4, 1, 1);

-- 插入测试团队数据
INSERT IGNORE INTO team (team_id, team_name, leader_student_id, max_member_num, current_member_num, team_description, status) VALUES
(1, '第一小组', '2023001', 3, 2, '专注于Web开发的小组', 1),
(2, '第二小组', '2023003', 3, 1, '专注于移动应用开发的小组', 1),
(3, '第三小组', '2023004', 4, 3, '专注于数据分析的小组', 1),
(5, '第五小组', '2023005', 3, 2, '专注于人工智能的小组', 1),
(12, '第十二小组', '2023002', 3, 1, '专注于系统开发的小组', 1);

-- 插入团队成员数据
INSERT IGNORE INTO team_member (team_id, student_id, role, status) VALUES
(1, '2023001', 1, 1), -- 组长
(1, '2023002', 0, 1), -- 普通成员
(2, '2023003', 1, 1), -- 组长
(3, '2023004', 1, 1), -- 组长
(3, '2023005', 0, 1), -- 普通成员
(5, '2023005', 1, 1), -- 组长
(12, '2023002', 1, 1); -- 组长

-- 查询验证数据
SELECT '=== 验证数据 ===' as info;

SELECT 'Teams:' as info;
SELECT team_id, team_name, leader_student_id, status FROM team WHERE status = 1 ORDER BY team_id;

SELECT 'Students:' as info;
SELECT student_id, real_name, major, class FROM student WHERE status = 1 ORDER BY student_id;

SELECT 'Course Designs:' as info;
SELECT cd_id, cd_name, difficulty_level, status FROM course_design WHERE status = 1 ORDER BY cd_id;

-- 显示可用的team_id和cd_id组合
SELECT '=== 可用的上传参数组合 ===' as info;
SELECT 
    t.team_id,
    t.team_name,
    cd.cd_id,
    cd.cd_name,
    CONCAT('teamId=', t.team_id, '&cdId=', cd.cd_id) as upload_params
FROM team t
CROSS JOIN course_design cd
WHERE t.status = 1 AND cd.status = 1
ORDER BY t.team_id, cd.cd_id;