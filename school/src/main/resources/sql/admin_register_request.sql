-- 管理员注册申请表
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


