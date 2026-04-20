package com.example.school.service.impl;

import com.example.school.entity.Team;
import com.example.school.mapper.TeamMapper;
import com.example.school.mapper.TeamMemberMapper;
import com.example.school.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 小组服务实现类（Service层）
 * 实现小组相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class TeamServiceImpl implements TeamService {
    
    @Autowired
    private TeamMapper teamMapper;
    
    @Autowired
    private TeamMemberMapper teamMemberMapper;
    
    @Override
    public Team getById(Integer teamId) {
        return teamMapper.selectById(teamId);
    }
    
    @Override
    public List<Team> getAll() {
        return teamMapper.selectAll();
    }
    
    @Override
    public Team getByLeaderId(String leaderStudentId) {
        return teamMapper.selectByLeaderId(leaderStudentId);
    }
    
    @Override
    public List<Team> getByCondition(String teamName, String leaderStudentId, Integer status) {
        return teamMapper.selectByCondition(teamName, leaderStudentId, status);
    }
    
    @Override
    @Transactional
    public boolean createTeam(Team team) {
        // 检查组长是否已经是其他小组的组长
        Team existing = teamMapper.selectByLeaderId(team.getLeaderStudentId());
        if (existing != null && existing.getStatus() == 1) {
            return false; // 该学生已经是其他小组的组长
        }
        // 设置默认值
        if (team.getTeamName() == null || team.getTeamName().isEmpty()) {
            team.setTeamName("默认小组");
        }
        if (team.getMaxMemberNum() == null) {
            team.setMaxMemberNum(3);
        }
        if (team.getCurrentMemberNum() == null) {
            team.setCurrentMemberNum(1); // 创建时至少包含组长
        }
        if (team.getStatus() == null) {
            team.setStatus(1);
        }
        // 创建小组
        int result = teamMapper.insert(team);
        if (result > 0 && team.getTeamId() != null) {
            // 自动将组长加入小组成员表
            com.example.school.entity.TeamMember member = new com.example.school.entity.TeamMember();
            member.setTeamId(team.getTeamId());
            member.setStudentId(team.getLeaderStudentId());
            teamMemberMapper.insert(member);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean update(Team team) {
        return teamMapper.update(team) > 0;
    }
    
    @Override
    @Transactional
    public boolean deleteById(Integer teamId) {
        // 删除小组成员（外键会自动级联删除）
        // 删除小组
        return teamMapper.deleteById(teamId) > 0;
    }
}


