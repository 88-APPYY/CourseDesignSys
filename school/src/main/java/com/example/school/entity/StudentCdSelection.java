package com.example.school.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 学生选题关联实体类
 * 对应数据库表：student_cd_selection
 * 
 * @author system
 */
@Data
public class StudentCdSelection {
    /**
     * 选题记录ID（主键，自增）
     */
    private Integer selectionId;

    /**
     * 学生学号（实际存储在student_id字段，通常为组长学号）
     */
    private String studentId;
    
    /**
     * 小组ID（外键）
     */
    private Integer teamId;
    
    /**
     * 课题ID（外键）
     */
    private Integer cdId;
    
    /**
     * 小组提交状态：0=未提交，1=已提交，2=已审核
     */
    private Integer submitStatus;
    
    /**
     * 小组成绩
     */
    private BigDecimal score;
    
    /**
     * 小组评语
     */
    private String comment;
    
    /**
     * 最后更新管理员ID（外键）
     */
    private Integer updateAdminId;
    
    /**
     * 选题时间
     */
    private LocalDateTime selectionTime;
    
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 小组名称（关联查询用，非数据库字段）
     */
    private String teamName;
    
    /**
     * 课题名称（关联查询用，非数据库字段）
     */
    private String cdName;
    
    /**
     * 更新管理员姓名（关联查询用，非数据库字段）
     */
    private String updateAdminName;
}

