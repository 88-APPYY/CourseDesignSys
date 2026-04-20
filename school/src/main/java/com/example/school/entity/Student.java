package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 学生实体类
 * 对应数据库表：student
 * 
 * @author system
 */
@Data
public class Student {
    /**
     * 学生学号（主键）
     */
    private String studentId;
    
    /**
     * 学生真实姓名
     */
    private String realName;
    
    /**
     * 性别：0=未知，1=男，2=女
     */
    private Integer gender;
    
    /**
     * 年级
     */
    private String grade;
    
    /**
     * 专业
     */
    private String major;
    
    /**
     * 班级
     */
    private String className;
    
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

