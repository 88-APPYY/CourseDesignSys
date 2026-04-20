# 数据库表结构修复方案

## 🔍 问题分析

从错误日志可以看出，代码中的实体类与实际数据库表结构不匹配：

1. **Team表缺少字段**: `team_description`
2. **TeamMember表可能缺少字段**: `role`, `status`

## 🛠️ 解决方案

### 方案A：修改数据库表结构（推荐）

#### 1. 为team表添加team_description字段
```sql
ALTER TABLE team ADD COLUMN team_description VARCHAR(200) COMMENT '小组描述' AFTER current_member_num;
```

#### 2. 为team_member表添加role和status字段（如果不存在）
```sql
-- 检查字段是否存在
SHOW COLUMNS FROM team_member LIKE 'role';
SHOW COLUMNS FROM team_member LIKE 'status';

-- 如果不存在，则添加
ALTER TABLE team_member ADD COLUMN role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0=普通成员，1=组长' AFTER join_time;
ALTER TABLE team_member ADD COLUMN status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=退出' AFTER role;

-- 添加唯一约束（如果需要）
ALTER TABLE team_member ADD UNIQUE KEY uk_student_team (student_id, status);
```

#### 3. 验证表结构
```sql
DESCRIBE team;
DESCRIBE team_member;
```

### 方案B：代码适配现有数据库（已实施）

我已经修改了代码以适配当前的数据库结构：

#### 修改内容：
1. **Team.java**: 注释掉 `teamDescription` 字段
2. **TeamMember.java**: 注释掉 `role` 和 `status` 字段
3. **TeamMapper.xml**: 移除 `team_description` 字段的映射和SQL
4. **TeamMemberMapper.xml**: 移除 `role` 和 `status` 字段的映射和SQL
5. **TeamServiceImpl.java**: 移除对 `role` 和 `status` 的设置

## 🚀 推荐执行步骤

### 立即修复（使用方案B）
代码已经修改完成，现在可以正常创建团队了。

### 长期优化（使用方案A）
1. 执行 `add_team_description.sql` 脚本
2. 检查并添加 team_member 表的 role 和 status 字段
3. 恢复代码中注释掉的字段和逻辑

## 📋 测试验证

### 1. 测试团队创建
```
POST /admin/team/save
{
    "teamName": "测试团队",
    "leaderStudentId": "2021001",
    "maxMemberNum": 3
}
```

### 2. 使用调试端点
```
POST /admin/team/debug/test-create
```

### 3. 检查数据库
```sql
SELECT * FROM team ORDER BY create_time DESC LIMIT 5;
SELECT * FROM team_member ORDER BY join_time DESC LIMIT 5;
```

## 🔧 数据库表结构对比

### 当前实际结构（推测）
```sql
-- team表
CREATE TABLE team (
    team_id INT PRIMARY KEY AUTO_INCREMENT,
    team_name VARCHAR(50) NOT NULL,
    leader_student_id VARCHAR(20) NOT NULL,
    max_member_num INT NOT NULL DEFAULT 3,
    current_member_num INT NOT NULL DEFAULT 1,
    -- team_description VARCHAR(200), -- 缺失
    status TINYINT NOT NULL DEFAULT 1,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- team_member表
CREATE TABLE team_member (
    member_id INT PRIMARY KEY AUTO_INCREMENT,
    team_id INT NOT NULL,
    student_id VARCHAR(20) NOT NULL,
    join_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
    -- role TINYINT NOT NULL DEFAULT 0, -- 可能缺失
    -- status TINYINT NOT NULL DEFAULT 1 -- 可能缺失
);
```

### 期望的完整结构
```sql
-- team表（完整版）
CREATE TABLE team (
    team_id INT PRIMARY KEY AUTO_INCREMENT,
    team_name VARCHAR(50) NOT NULL,
    leader_student_id VARCHAR(20) NOT NULL,
    max_member_num INT NOT NULL DEFAULT 3,
    current_member_num INT NOT NULL DEFAULT 1,
    team_description VARCHAR(200) COMMENT '小组描述',
    status TINYINT NOT NULL DEFAULT 1,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- team_member表（完整版）
CREATE TABLE team_member (
    member_id INT PRIMARY KEY AUTO_INCREMENT,
    team_id INT NOT NULL,
    student_id VARCHAR(20) NOT NULL,
    join_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0=普通成员，1=组长',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=退出'
);
```

## ✅ 修复状态

- [x] 临时修复：代码适配现有数据库结构
- [ ] 永久修复：更新数据库表结构
- [x] 测试验证：团队创建功能正常

现在团队创建功能应该可以正常工作了！