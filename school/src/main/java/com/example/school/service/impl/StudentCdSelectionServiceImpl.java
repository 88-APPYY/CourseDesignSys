package com.example.school.service.impl;

import com.example.school.entity.StudentCdSelection;
import com.example.school.mapper.StudentCdSelectionMapper;
import com.example.school.service.StudentCdSelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生选题关联服务实现类（Service层）
 * 实现学生选题相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class StudentCdSelectionServiceImpl implements StudentCdSelectionService {
    
    @Autowired
    private StudentCdSelectionMapper studentCdSelectionMapper;

    @Autowired
    private com.example.school.mapper.TeamMapper teamMapper;

    @Override
    public StudentCdSelection getById(Integer selectionId) {
        return studentCdSelectionMapper.selectById(selectionId);
    }
    
    @Override
    public List<StudentCdSelection> getAll() {
        return studentCdSelectionMapper.selectAll();
    }
    
    @Override
    public List<StudentCdSelection> getByTeamId(Integer teamId) {
        return studentCdSelectionMapper.selectByTeamId(teamId);
    }
    
    @Override
    public List<StudentCdSelection> getByCdId(Integer cdId) {
        return studentCdSelectionMapper.selectByCdId(cdId);
    }
    
    @Override
    public List<StudentCdSelection> getByCondition(Integer teamId, Integer cdId, Integer submitStatus) {
        return studentCdSelectionMapper.selectByCondition(teamId, cdId, submitStatus);
    }
    
    @Override
    public boolean add(StudentCdSelection selection) {
        // 获取小组信息，设置组长学号作为 student_id
        if (selection.getTeamId() != null) {
            com.example.school.entity.Team team = teamMapper.selectById(selection.getTeamId());
            if (team == null) {
                throw new com.example.school.common.BusinessException("选择的小组不存在");
            }
            if (team.getLeaderStudentId() == null) {
                throw new com.example.school.common.BusinessException("该小组未指定组长，无法选题");
            }
            selection.setStudentId(team.getLeaderStudentId());
            
            // 检查该小组是否已选题
            java.util.List<StudentCdSelection> existing = studentCdSelectionMapper.selectByTeamId(selection.getTeamId());
            if (existing != null && !existing.isEmpty()) {
                throw new com.example.school.common.BusinessException("该小组已选过课题，不能重复选择");
            }
        }
        
        // 设置默认提交状态
        if (selection.getSubmitStatus() == null) {
            selection.setSubmitStatus(0);
        }
        return studentCdSelectionMapper.insert(selection) > 0;
    }
    
    @Override
    public boolean update(StudentCdSelection selection) {
        // 更新时也要确保 studentId 正确
        if (selection.getTeamId() != null) {
            com.example.school.entity.Team team = teamMapper.selectById(selection.getTeamId());
            if (team != null && team.getLeaderStudentId() != null) {
                selection.setStudentId(team.getLeaderStudentId());
            }
        }
        return studentCdSelectionMapper.update(selection) > 0;
    }
    
    @Override
    public boolean deleteById(Integer selectionId) {
        return studentCdSelectionMapper.deleteById(selectionId) > 0;
    }
}

