package com.example.school.service.impl;

import com.example.school.entity.Student;
import com.example.school.mapper.StudentMapper;
import com.example.school.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生服务实现类（Service层）
 * 实现学生相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class StudentServiceImpl implements StudentService {
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Override
    public Student getById(String studentId) {
        return studentMapper.selectById(studentId);
    }
    
    @Override
    public List<Student> getAll() {
        return studentMapper.selectAll();
    }
    
    @Override
    public List<Student> getByCondition(String studentId, String realName, String major) {
        return studentMapper.selectByCondition(studentId, realName, major);
    }
    
    @Override
    public boolean add(Student student) {
        // 检查学号是否已存在
        Student existing = studentMapper.selectById(student.getStudentId());
        if (existing != null) {
            return false;
        }
        // 设置默认状态
        if (student.getStatus() == null) {
            student.setStatus(1);
        }
        // 设置默认性别
        if (student.getGender() == null) {
            student.setGender(0);
        }
        return studentMapper.insert(student) > 0;
    }
    
    @Override
    public boolean update(Student student) {
        return studentMapper.update(student) > 0;
    }
    
    @Override
    public boolean deleteById(String studentId) {
        return studentMapper.deleteById(studentId) > 0;
    }
}

