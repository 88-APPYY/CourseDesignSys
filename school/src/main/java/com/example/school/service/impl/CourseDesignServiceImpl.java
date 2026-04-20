package com.example.school.service.impl;

import com.example.school.entity.CourseDesign;
import com.example.school.mapper.CourseDesignMapper;
import com.example.school.service.CourseDesignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 课程设计课题服务实现类（Service层）
 * 实现课程设计课题相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class CourseDesignServiceImpl implements CourseDesignService {
    
    @Autowired
    private CourseDesignMapper courseDesignMapper;
    
    @Override
    public CourseDesign getById(Integer cdId) {
        return courseDesignMapper.selectById(cdId);
    }
    
    @Override
    public List<CourseDesign> getAll() {
        return courseDesignMapper.selectAll();
    }
    
    @Override
    public List<CourseDesign> getByCondition(String cdName, String guideTeacherId, Integer status) {
        return courseDesignMapper.selectByCondition(cdName, guideTeacherId, status);
    }
    
    @Override
    public boolean add(CourseDesign courseDesign) {
        // 设置默认难度等级
        if (courseDesign.getDifficultyLevel() == null) {
            courseDesign.setDifficultyLevel(2);
        }
        // 设置默认最大选课人数
        if (courseDesign.getMaxStudentNum() == null) {
            courseDesign.setMaxStudentNum(5);
        }
        // 设置默认状态
        if (courseDesign.getStatus() == null) {
            courseDesign.setStatus(1);
        }
        return courseDesignMapper.insert(courseDesign) > 0;
    }
    
    @Override
    public boolean update(CourseDesign courseDesign) {
        return courseDesignMapper.update(courseDesign) > 0;
    }
    
    @Override
    public boolean deleteById(Integer cdId) {
        return courseDesignMapper.deleteById(cdId) > 0;
    }
}

