package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 小组成员实体类
 * 对应数据库表：team_member
 * 
 * @author system
 */
@Data
public class TeamMember {
    /**
     * 成员记录ID（主键，自增）
     */
    private Integer memberId;
    
    /**
     * 小组ID（外键）
     */
    private Integer teamId;
    
    /**
     * 学生学号（外键）
     */
    private String studentId;
    
    /**
     * 加入时间
     */
    private LocalDateTime joinTime;
    
    /**
     * 学生姓名（关联查询用，非数据库字段）
     */
    private String studentName;
    
    /**
     * 小组名称（关联查询用，非数据库字段）
     */
    private String teamName;
}


