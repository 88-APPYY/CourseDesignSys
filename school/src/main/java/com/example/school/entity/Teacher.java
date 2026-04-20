package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师实体类
 * 对应数据库表：teacher
 * 
 * @author system
 */
@Data
public class Teacher {
    /**
     * 教师工号（主键）
     */
    private String teacherId;
    
    /**
     * 教师真实姓名
     */
    private String realName;
    
    /**
     * 性别：0=未知，1=男，2=女
     */
    private Integer gender;
    
    /**
     * 所属院系
     */
    private String department;
    
    /**
     * 职称
     */
    private String title;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 状态：1=正常，0=注销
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

