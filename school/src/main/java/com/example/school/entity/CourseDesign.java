package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课程设计课题实体类
 * 对应数据库表：course_design
 * 
 * @author system
 */
@Data
public class CourseDesign {
    /**
     * 课题ID（主键，自增）
     */
    private Integer cdId;
    
    /**
     * 课题名称
     */
    private String cdName;
    
    /**
     * 课题描述
     */
    private String cdDescription;
    
    /**
     * 课题要求
     */
    private String cdRequirement;
    
    /**
     * 难度等级：1=简单，2=中等，3=困难
     */
    private Integer difficultyLevel;
    
    /**
     * 最大选课人数
     */
    private Integer maxStudentNum;
    
    /**
     * 指导教师工号（外键）
     */
    private String guideTeacherId;
    
    /**
     * 创建管理员ID（外键）
     */
    private Integer createAdminId;
    
    /**
     * 状态：1=开放选课，2=选课结束，0=禁用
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
    
    /**
     * 指导教师姓名（关联查询用，非数据库字段）
     */
    private String guideTeacherName;
    
    /**
     * 创建管理员姓名（关联查询用，非数据库字段）
     */
    private String createAdminName;
}

