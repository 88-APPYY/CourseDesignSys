package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 管理员注册申请实体类
 * 对应数据库表：admin_register_request
 * 
 * @author system
 */
@Data
public class AdminRegisterRequest {
    /**
     * 申请ID（主键，自增）
     */
    private Integer requestId;
    
    /**
     * 申请用户名（唯一）
     */
    private String username;
    
    /**
     * 申请密码（加密存储）
     */
    private String password;
    
    /**
     * 申请人真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 申请理由/说明
     */
    private String reason;
    
    /**
     * 申请状态：0=待审核，1=已通过，2=已拒绝
     */
    private Integer status;
    
    /**
     * 审核管理员ID（外键）
     */
    private Integer reviewAdminId;
    
    /**
     * 审核意见
     */
    private String reviewComment;
    
    /**
     * 申请时间
     */
    private LocalDateTime requestTime;
    
    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;
    
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 审核管理员姓名（关联查询用，非数据库字段）
     */
    private String reviewAdminName;
}


