package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 管理员实体类
 * 对应数据库表：sys_admin
 * 
 * @author system
 */
@Data
public class SysAdmin {
    /**
     * 管理员ID（主键，自增）
     */
    private Integer id;
    
    /**
     * 登录用户名（唯一）
     */
    private String username;
    
    /**
     * 登录密码（加密存储）
     */
    private String password;
    
    /**
     * 管理员真实姓名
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
     * 状态：1=启用，0=禁用
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
}

