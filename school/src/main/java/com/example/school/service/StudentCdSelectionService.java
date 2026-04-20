package com.example.school.service;

import com.example.school.entity.StudentCdSelection;
import java.util.List;

/**
 * 学生选题关联服务接口（Service层）
 * 提供学生选题相关的业务逻辑操作
 * 
 * @author system
 */
public interface StudentCdSelectionService {
    
    /**
     * 根据ID查询选题记录
     * 
     * @param selectionId 选题记录ID
     * @return 选题记录
     */
    StudentCdSelection getById(Integer selectionId);
    
    /**
     * 查询所有选题记录
     * 
     * @return 选题记录列表
     */
    List<StudentCdSelection> getAll();
    
    /**
     * 根据小组ID查询选题记录
     * 
     * @param teamId 小组ID
     * @return 选题记录列表
     */
    List<StudentCdSelection> getByTeamId(Integer teamId);
    
    /**
     * 根据课题ID查询选题记录
     * 
     * @param cdId 课题ID
     * @return 选题记录列表
     */
    List<StudentCdSelection> getByCdId(Integer cdId);
    
    /**
     * 根据条件查询选题记录
     * 
     * @param teamId 小组ID（可选）
     * @param cdId 课题ID（可选）
     * @param submitStatus 提交状态（可选）
     * @return 选题记录列表
     */
    List<StudentCdSelection> getByCondition(Integer teamId, Integer cdId, Integer submitStatus);
    
    /**
     * 新增选题记录
     * 
     * @param selection 选题记录
     * @return 是否成功
     */
    boolean add(StudentCdSelection selection);
    
    /**
     * 更新选题记录
     * 
     * @param selection 选题记录
     * @return 是否成功
     */
    boolean update(StudentCdSelection selection);
    
    /**
     * 根据ID删除选题记录
     * 
     * @param selectionId 选题记录ID
     * @return 是否成功
     */
    boolean deleteById(Integer selectionId);
}

