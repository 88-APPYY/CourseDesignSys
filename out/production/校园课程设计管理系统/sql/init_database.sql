-- 校园课程设计管理系统 - 完整数据库初始化脚本
-- 创建数据库（若不存在）
CREATE DATABASE IF NOT EXISTS campus_course_design DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE campus_course_design;

-- 1. 管理员表
CREATE TABLE IF NOT EXISTS sys_admin (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '登录用户名',
    password VARCHAR(64) NOT NULL COMMENT '登录密码（加密存储）',
    real_name VARCHAR(20) NOT NULL COMMENT '管理员真实姓名',
    phone VARCHAR(11) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=启用，0=禁用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员账号表';

-- 2. 学生表
CREATE TABLE IF NOT EXISTS student (
    student_id VARCHAR(20) PRIMARY KEY COMMENT '学生学号',
    real_name VARCHAR(20) NOT NULL COMMENT '学生真实姓名',
    gender TINYINT NOT NULL DEFAULT 0 COMMENT '性别：0=未知，1=男，2=女',
    grade VARCHAR(10) NOT NULL COMMENT '年级',
    major VARCHAR(50) NOT NULL COMMENT '专业',
    class VARCHAR(20) NOT NULL COMMENT '班级',
    phone VARCHAR(11) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=注销',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';

-- 3. 教师表
CREATE TABLE IF NOT EXISTS teacher (
    teacher_id VARCHAR(20) PRIMARY KEY COMMENT '教师工号',
    real_name VARCHAR(20) NOT NULL COMMENT '教师真实姓名',
    gender TINYINT NOT NULL DEFAULT 0 COMMENT '性别：0=未知，1=男，2=女',
    department VARCHAR(50) NOT NULL COMMENT '所属院系',
    title VARCHAR(20) COMMENT '职称',
    phone VARCHAR(11) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=注销',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师信息表';

-- 4. 课程设计课题表
CREATE TABLE IF NOT EXISTS course_design (
    cd_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '课题ID',
    cd_name VARCHAR(100) NOT NULL COMMENT '课题名称',
    cd_description TEXT COMMENT '课题描述',
    cd_requirement VARCHAR(200) COMMENT '课题要求',
    difficulty_level TINYINT NOT NULL DEFAULT 2 COMMENT '难度等级：1=简单，2=中等，3=困难',
    max_student_num INT NOT NULL DEFAULT 5 COMMENT '最大选课人数',
    guide_teacher_id VARCHAR(20) COMMENT '指导教师工号',
    create_admin_id INT NOT NULL COMMENT '创建管理员ID',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=开放选课，2=选课结束，0=禁用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    -- 外键约束
    FOREIGN KEY (guide_teacher_id) REFERENCES teacher(teacher_id) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (create_admin_id) REFERENCES sys_admin(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    -- 索引优化
    INDEX idx_guide_teacher (guide_teacher_id),
    INDEX idx_create_admin (create_admin_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程设计课题表';

-- 5. 学生选题关联表
CREATE TABLE IF NOT EXISTS student_cd_selection (
    selection_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '选题记录ID',
    student_id VARCHAR(20) NOT NULL COMMENT '学生学号',
    cd_id INT NOT NULL COMMENT '课题ID',
    submit_status TINYINT NOT NULL DEFAULT 0 COMMENT '提交状态：0=未提交，1=已提交，2=已审核',
    score DECIMAL(5,1) COMMENT '成绩',
    comment VARCHAR(200) COMMENT '评语',
    update_admin_id INT COMMENT '最后更新管理员ID',
    selection_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '选题时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    -- 唯一约束：同一学生不能重复选同一课题
    UNIQUE KEY uk_student_cd (student_id, cd_id),
    -- 外键约束
    FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (cd_id) REFERENCES course_design(cd_id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (update_admin_id) REFERENCES sys_admin(id) ON DELETE SET NULL ON UPDATE CASCADE,
    -- 索引优化
    INDEX idx_student (student_id),
    INDEX idx_cd (cd_id),
    INDEX idx_update_admin (update_admin_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生选题关联表';

-- 6. 小组表
CREATE TABLE IF NOT EXISTS team (
    team_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '小组ID',
    team_name VARCHAR(50) NOT NULL COMMENT '小组名称',
    leader_student_id VARCHAR(20) NOT NULL COMMENT '组长学生学号',
    max_member_num INT NOT NULL DEFAULT 3 COMMENT '最大成员数',
    current_member_num INT NOT NULL DEFAULT 1 COMMENT '当前成员数',
    team_description VARCHAR(200) COMMENT '小组描述',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=解散',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    -- 外键约束
    FOREIGN KEY (leader_student_id) REFERENCES student(student_id) ON DELETE RESTRICT ON UPDATE CASCADE,
    -- 索引优化
    INDEX idx_leader_student (leader_student_id),
    INDEX idx_team_name (team_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生小组表';

-- 7. 小组成员表
CREATE TABLE IF NOT EXISTS team_member (
    member_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '成员ID',
    team_id INT NOT NULL COMMENT '小组ID',
    student_id VARCHAR(20) NOT NULL COMMENT '学生学号',
    join_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
    role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0=普通成员，1=组长',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=退出',
    -- 唯一约束：同一学生不能同时属于多个小组
    UNIQUE KEY uk_student_team (student_id, status),
    -- 外键约束
    FOREIGN KEY (team_id) REFERENCES team(team_id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
    -- 索引优化
    INDEX idx_team (team_id),
    INDEX idx_student (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小组成员表';

-- 8. 文件提交表
CREATE TABLE IF NOT EXISTS cd_file_submit (
    file_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '文件提交记录ID',
    team_id INT NOT NULL COMMENT '小组ID',
    cd_id INT NOT NULL COMMENT '课题ID',
    file_name VARCHAR(255) NOT NULL COMMENT '文件名',
    original_file_name VARCHAR(255) NOT NULL COMMENT '原始文件名',
    file_path VARCHAR(500) NOT NULL COMMENT '文件存储路径',
    file_size DECIMAL(10,2) NOT NULL COMMENT '文件大小（MB）',
    file_type VARCHAR(50) NOT NULL COMMENT '文件类型',
    file_extension VARCHAR(10) NOT NULL COMMENT '文件扩展名',
    file_md5 VARCHAR(32) COMMENT '文件MD5值',
    submit_student_id VARCHAR(20) COMMENT '提交学生学号',
    submit_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
    audit_admin_id INT COMMENT '审核管理员ID',
    audit_status TINYINT NOT NULL DEFAULT 0 COMMENT '审核状态：0=未审核，1=审核通过，2=审核驳回，3=需要修改',
    audit_remark VARCHAR(500) COMMENT '审核意见',
    audit_time DATETIME COMMENT '审核时间',
    download_count INT NOT NULL DEFAULT 0 COMMENT '下载次数',
    version INT NOT NULL DEFAULT 1 COMMENT '文件版本',
    parent_file_id INT COMMENT '父文件ID（用于版本控制）',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否已删除：0=未删除，1=已删除',
    delete_time DATETIME COMMENT '删除时间',
    delete_admin_id INT COMMENT '删除管理员ID',
    -- 外键约束
    FOREIGN KEY (team_id) REFERENCES team(team_id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (cd_id) REFERENCES course_design(cd_id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (submit_student_id) REFERENCES student(student_id) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (audit_admin_id) REFERENCES sys_admin(id) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (parent_file_id) REFERENCES cd_file_submit(file_id) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (delete_admin_id) REFERENCES sys_admin(id) ON DELETE SET NULL ON UPDATE CASCADE,
    -- 唯一约束：同一小组同一课题同一版本只能有一个文件
    UNIQUE KEY uk_team_cd_version (team_id, cd_id, version, is_deleted),
    -- 索引优化
    INDEX idx_team (team_id),
    INDEX idx_cd (cd_id),
    INDEX idx_submit_student (submit_student_id),
    INDEX idx_audit_admin (audit_admin_id),
    INDEX idx_audit_status (audit_status),
    INDEX idx_submit_time (submit_time),
    INDEX idx_file_md5 (file_md5),
    INDEX idx_parent_file (parent_file_id),
    INDEX idx_is_deleted (is_deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程设计文件提交记录表';

-- 9. 管理员注册申请表
CREATE TABLE IF NOT EXISTS admin_register_request (
    request_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '申请ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '申请用户名',
    password VARCHAR(64) NOT NULL COMMENT '申请密码（加密存储）',
    real_name VARCHAR(20) NOT NULL COMMENT '申请人真实姓名',
    phone VARCHAR(11) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    reason VARCHAR(500) COMMENT '申请理由/说明',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '申请状态：0=待审核，1=已通过，2=已拒绝',
    review_admin_id INT COMMENT '审核管理员ID',
    review_comment VARCHAR(200) COMMENT '审核意见',
    request_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    review_time DATETIME COMMENT '审核时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    -- 外键约束
    FOREIGN KEY (review_admin_id) REFERENCES sys_admin(id) ON DELETE SET NULL ON UPDATE CASCADE,
    -- 索引优化
    INDEX idx_status (status),
    INDEX idx_review_admin (review_admin_id),
    INDEX idx_request_time (request_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员注册申请表';

-- 插入默认管理员账号（密码：admin，未加密，仅用于测试）
-- 注意：生产环境请使用BCrypt加密后的密码
INSERT INTO sys_admin (username, password, real_name, status) 
VALUES ('admin', 'admin', '系统管理员', 1)
ON DUPLICATE KEY UPDATE username=username;


