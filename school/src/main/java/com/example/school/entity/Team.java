package com.example.school.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 学生小组实体类
 * 对应数据库表：team
 * 
 * @author system
 */
@Data
public class Team {
    /**
     * 小组ID（主键，自增）
     */
    private Integer teamId;
    
    /**
     * 小组名称
     */
    private String teamName;
    
    /**
     * 组长学号（外键）
     */
    private String leaderStudentId;
    
    /**
     * 最大成员数（默认3人以内）
     */
    private Integer maxMemberNum;
    
    /**
     * 当前成员数
     */
    private Integer currentMemberNum;
    
    /**
     * 状态：1=正常，0=解散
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
     * 组长姓名（关联查询用，非数据库字段）
     */
    private String leaderName;
}


