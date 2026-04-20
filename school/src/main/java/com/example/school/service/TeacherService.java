package com.example.school.service;

import com.example.school.entity.Teacher;
import java.util.List;

/**
 * 教师服务接口（Service层）
 * 提供教师相关的业务逻辑操作
 * 
 * @author system
 */
public interface TeacherService {
    
    /**
     * 根据工号查询教师
     * 
     * @param teacherId 教师工号
     * @return 教师信息
     */
    Teacher getById(String teacherId);
    
    /**
     * 查询所有教师
     * 
     * @return 教师列表
     */
    List<Teacher> getAll();
    
    /**
     * 根据条件查询教师
     * 
     * @param teacherId 工号（可选）
     * @param realName 姓名（可选）
     * @param department 院系（可选）
     * @return 教师列表
     */
    List<Teacher> getByCondition(String teacherId, String realName, String department);
    
    /**
     * 新增教师
     * 
     * @param teacher 教师信息
     * @return 是否成功
     */
    boolean add(Teacher teacher);
    
    /**
     * 更新教师信息
     * 
     * @param teacher 教师信息
     * @return 是否成功
     */
    boolean update(Teacher teacher);
    
    /**
     * 根据工号删除教师
     * 
     * @param teacherId 教师工号
     * @return 是否成功
     */
    boolean deleteById(String teacherId);
}

