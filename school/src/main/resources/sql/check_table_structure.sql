-- 检查实际的数据库表结构
DESCRIBE team;
DESCRIBE team_member;
DESCRIBE student;

-- 检查是否有role和status字段
SHOW COLUMNS FROM team_member LIKE 'role';
SHOW COLUMNS FROM team_member LIKE 'status';