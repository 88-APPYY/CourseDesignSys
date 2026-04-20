package com.example.school.service;

import com.example.school.entity.Team;
import java.util.List;

/**
 * 小组服务接口（Service层）
 * 提供小组相关的业务逻辑操作
 * 
 * @author system
 */
public interface TeamService {
    
    /**
     * 根据ID查询小组
     * 
     * @param teamId 小组ID
     * @return 小组信息
     */
    Team getById(Integer teamId);
    
    /**
     * 查询所有小组
     * 
     * @return 小组列表
     */
    List<Team> getAll();
    
    /**
     * 根据组长学号查询小组
     * 
     * @param leaderStudentId 组长学号
     * @return 小组信息
     */
    Team getByLeaderId(String leaderStudentId);
    
    /**
     * 根据条件查询小组
     * 
     * @param teamName 小组名称（可选）
     * @param leaderStudentId 组长学号（可选）
     * @param status 状态（可选）
     * @return 小组列表
     */
    List<Team> getByCondition(String teamName, String leaderStudentId, Integer status);
    
    /**
     * 创建小组
     * 
     * @param team 小组信息
     * @return 是否成功
     */
    boolean createTeam(Team team);
    
    /**
     * 更新小组信息
     * 
     * @param team 小组信息
     * @return 是否成功
     */
    boolean update(Team team);
    
    /**
     * 根据ID删除小组
     * 
     * @param teamId 小组ID
     * @return 是否成功
     */
    boolean deleteById(Integer teamId);
}


