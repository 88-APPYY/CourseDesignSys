package com.example.school.mapper;

import com.example.school.entity.TeamMember;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 小组成员Mapper接口
 * 提供小组成员相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface TeamMemberMapper {
    
    /**
     * 根据ID查询成员记录
     * 
     * @param memberId 成员记录ID
     * @return 成员记录
     */
    TeamMember selectById(@Param("memberId") Integer memberId);
    
    /**
     * 查询所有成员记录（包含关联信息）
     * 
     * @return 成员记录列表
     */
    List<TeamMember> selectAll();
    
    /**
     * 根据小组ID查询成员列表
     * 
     * @param teamId 小组ID
     * @return 成员记录列表
     */
    List<TeamMember> selectByTeamId(@Param("teamId") Integer teamId);
    
    /**
     * 根据学生学号查询成员记录
     * 
     * @param studentId 学生学号
     * @return 成员记录
     */
    TeamMember selectByStudentId(@Param("studentId") String studentId);
    
    /**
     * 插入成员记录
     * 
     * @param member 成员记录
     * @return 影响行数
     */
    int insert(TeamMember member);
    
    /**
     * 根据ID删除成员记录
     * 
     * @param memberId 成员记录ID
     * @return 影响行数
     */
    int deleteById(@Param("memberId") Integer memberId);
    
    /**
     * 根据小组ID和学生学号删除成员记录
     * 
     * @param teamId 小组ID
     * @param studentId 学生学号
     * @return 影响行数
     */
    int deleteByTeamAndStudent(@Param("teamId") Integer teamId, @Param("studentId") String studentId);
    
    /**
     * 统计小组的成员数
     * 
     * @param teamId 小组ID
     * @return 成员数
     */
    int countByTeamId(@Param("teamId") Integer teamId);
}


