package com.example.school.service.impl;

import com.example.school.entity.Team;
import com.example.school.entity.TeamMember;
import com.example.school.mapper.TeamMapper;
import com.example.school.mapper.TeamMemberMapper;
import com.example.school.service.TeamMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 小组成员服务实现类（Service层）
 * 实现小组成员相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class TeamMemberServiceImpl implements TeamMemberService {
    
    @Autowired
    private TeamMemberMapper teamMemberMapper;
    
    @Autowired
    private TeamMapper teamMapper;
    
    @Override
    public TeamMember getById(Integer memberId) {
        return teamMemberMapper.selectById(memberId);
    }
    
    @Override
    public List<TeamMember> getAll() {
        return teamMemberMapper.selectAll();
    }
    
    @Override
    public List<TeamMember> getByTeamId(Integer teamId) {
        return teamMemberMapper.selectByTeamId(teamId);
    }
    
    @Override
    public TeamMember getByStudentId(String studentId) {
        return teamMemberMapper.selectByStudentId(studentId);
    }
    
    @Override
    @Transactional
    public boolean addMember(Integer teamId, String studentId) {
        // 检查学生是否已在其他小组
        TeamMember existing = teamMemberMapper.selectByStudentId(studentId);
        if (existing != null) {
            return false; // 学生已在其他小组
        }
        // 检查小组是否存在
        Team team = teamMapper.selectById(teamId);
        if (team == null || team.getStatus() != 1) {
            return false; // 小组不存在或已解散
        }
        // 检查是否超过最大成员数
        int currentCount = teamMemberMapper.countByTeamId(teamId);
        if (currentCount >= team.getMaxMemberNum()) {
            return false; // 小组已满
        }
        // 添加成员
        TeamMember member = new TeamMember();
        member.setTeamId(teamId);
        member.setStudentId(studentId);
        int result = teamMemberMapper.insert(member);
        if (result > 0) {
            // 更新小组当前成员数
            teamMapper.updateMemberNum(teamId, currentCount + 1);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean removeMember(Integer memberId) {
        TeamMember member = teamMemberMapper.selectById(memberId);
        if (member == null) {
            return false;
        }
        int result = teamMemberMapper.deleteById(memberId);
        if (result > 0) {
            // 更新小组当前成员数
            int currentCount = teamMemberMapper.countByTeamId(member.getTeamId());
            teamMapper.updateMemberNum(member.getTeamId(), currentCount);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean removeMemberByTeamAndStudent(Integer teamId, String studentId) {
        int result = teamMemberMapper.deleteByTeamAndStudent(teamId, studentId);
        if (result > 0) {
            // 更新小组当前成员数
            int currentCount = teamMemberMapper.countByTeamId(teamId);
            teamMapper.updateMemberNum(teamId, currentCount);
            return true;
        }
        return false;
    }
}


