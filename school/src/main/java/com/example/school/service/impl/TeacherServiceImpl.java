package com.example.school.service.impl;

import com.example.school.entity.Teacher;
import com.example.school.mapper.TeacherMapper;
import com.example.school.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 教师服务实现类（Service层）
 * 实现教师相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class TeacherServiceImpl implements TeacherService {
    
    @Autowired
    private TeacherMapper teacherMapper;
    
    @Override
    public Teacher getById(String teacherId) {
        return teacherMapper.selectById(teacherId);
    }
    
    @Override
    public List<Teacher> getAll() {
        return teacherMapper.selectAll();
    }
    
    @Override
    public List<Teacher> getByCondition(String teacherId, String realName, String department) {
        return teacherMapper.selectByCondition(teacherId, realName, department);
    }
    
    @Override
    public boolean add(Teacher teacher) {
        // 检查工号是否已存在
        Teacher existing = teacherMapper.selectById(teacher.getTeacherId());
        if (existing != null) {
            return false;
        }
        // 设置默认状态
        if (teacher.getStatus() == null) {
            teacher.setStatus(1);
        }
        // 设置默认性别
        if (teacher.getGender() == null) {
            teacher.setGender(0);
        }
        return teacherMapper.insert(teacher) > 0;
    }
    
    @Override
    public boolean update(Teacher teacher) {
        return teacherMapper.update(teacher) > 0;
    }
    
    @Override
    public boolean deleteById(String teacherId) {
        return teacherMapper.deleteById(teacherId) > 0;
    }
}

