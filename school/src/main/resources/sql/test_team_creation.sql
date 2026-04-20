-- 测试团队创建的SQL脚本
-- 首先确保有测试学生数据

-- 插入测试学生（如果不存在）
INSERT IGNORE INTO student (student_id, real_name, gender, grade, major, class, status) VALUES
('20010019', '测试学生1', 1, '2020', '计算机科学与技术', '计科1班', 1),
('20010020', '测试学生2', 2, '2020', '软件工程', '软工1班', 1);

-- 查看现有学生
SELECT '=== 现有学生 ===' as info;
SELECT student_id, real_name, major, class FROM student WHERE status = 1 ORDER BY student_id;

-- 查看现有团队
SELECT '=== 现有团队 ===' as info;
SELECT team_id, team_name, leader_student_id, status FROM team WHERE status = 1 ORDER BY team_id;

-- 测试手动创建团队
INSERT IGNORE INTO team (team_name, leader_student_id, max_member_num, current_member_num, team_description, status) 
VALUES ('测试团队1', '20010019', 3, 1, '这是一个测试团队', 1);

-- 获取刚创建的团队ID
SET @team_id = LAST_INSERT_ID();

-- 添加团队成员
INSERT IGNORE INTO team_member (team_id, student_id, role, status) 
VALUES (@team_id, '20010019', 1, 1);

-- 验证创建结果
SELECT '=== 创建结果 ===' as info;
SELECT t.team_id, t.team_name, t.leader_student_id, t.team_description, s.real_name as leader_name
FROM team t
LEFT JOIN student s ON t.leader_student_id = s.student_id
WHERE t.team_id = @team_id;

SELECT '=== 团队成员 ===' as info;
SELECT tm.team_id, tm.student_id, tm.role, tm.status, s.real_name
FROM team_member tm
LEFT JOIN student s ON tm.student_id = s.student_id
WHERE tm.team_id = @team_id;