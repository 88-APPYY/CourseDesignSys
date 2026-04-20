package com.example.school.service;

import com.example.school.entity.Student;
import java.util.List;

/**
 * 学生服务接口（Service层）
 * 提供学生相关的业务逻辑操作
 * 
 * @author system
 */
public interface StudentService {
    
    /**
     * 根据学号查询学生
     * 
     * @param studentId 学生学号
     * @return 学生信息
     */
    Student getById(String studentId);
    
    /**
     * 查询所有学生
     * 
     * @return 学生列表
     */
    List<Student> getAll();
    
    /**
     * 根据条件查询学生
     * 
     * @param studentId 学号（可选）
     * @param realName 姓名（可选）
     * @param major 专业（可选）
     * @return 学生列表
     */
    List<Student> getByCondition(String studentId, String realName, String major);
    
    /**
     * 新增学生
     * 
     * @param student 学生信息
     * @return 是否成功
     */
    boolean add(Student student);
    
    /**
     * 更新学生信息
     * 
     * @param student 学生信息
     * @return 是否成功
     */
    boolean update(Student student);
    
    /**
     * 根据学号删除学生
     * 
     * @param studentId 学生学号
     * @return 是否成功
     */
    boolean deleteById(String studentId);
}

