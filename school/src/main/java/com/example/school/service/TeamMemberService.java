package com.example.school.service;

import com.example.school.entity.TeamMember;
import java.util.List;

/**
 * 小组成员服务接口（Service层）
 * 提供小组成员相关的业务逻辑操作
 * 
 * @author system
 */
public interface TeamMemberService {
    
    /**
     * 根据ID查询成员记录
     * 
     * @param memberId 成员记录ID
     * @return 成员记录
     */
    TeamMember getById(Integer memberId);
    
    /**
     * 查询所有成员记录
     * 
     * @return 成员记录列表
     */
    List<TeamMember> getAll();
    
    /**
     * 根据小组ID查询成员列表
     * 
     * @param teamId 小组ID
     * @return 成员记录列表
     */
    List<TeamMember> getByTeamId(Integer teamId);
    
    /**
     * 根据学生学号查询成员记录
     * 
     * @param studentId 学生学号
     * @return 成员记录
     */
    TeamMember getByStudentId(String studentId);
    
    /**
     * 添加成员到小组
     * 
     * @param teamId 小组ID
     * @param studentId 学生学号
     * @return 是否成功
     */
    boolean addMember(Integer teamId, String studentId);
    
    /**
     * 从小组移除成员
     * 
     * @param memberId 成员记录ID
     * @return 是否成功
     */
    boolean removeMember(Integer memberId);
    
    /**
     * 根据小组ID和学生学号移除成员
     * 
     * @param teamId 小组ID
     * @param studentId 学生学号
     * @return 是否成功
     */
    boolean removeMemberByTeamAndStudent(Integer teamId, String studentId);
}


