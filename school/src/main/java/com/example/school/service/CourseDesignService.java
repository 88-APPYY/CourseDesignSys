package com.example.school.service;

import com.example.school.entity.CourseDesign;
import java.util.List;

/**
 * 课程设计课题服务接口（Service层）
 * 提供课程设计课题相关的业务逻辑操作
 * 
 * @author system
 */
public interface CourseDesignService {
    
    /**
     * 根据ID查询课题
     * 
     * @param cdId 课题ID
     * @return 课题信息
     */
    CourseDesign getById(Integer cdId);
    
    /**
     * 查询所有课题
     * 
     * @return 课题列表
     */
    List<CourseDesign> getAll();
    
    /**
     * 根据条件查询课题
     * 
     * @param cdName 课题名称（可选）
     * @param guideTeacherId 指导教师工号（可选）
     * @param status 状态（可选）
     * @return 课题列表
     */
    List<CourseDesign> getByCondition(String cdName, String guideTeacherId, Integer status);
    
    /**
     * 新增课题
     * 
     * @param courseDesign 课题信息
     * @return 是否成功
     */
    boolean add(CourseDesign courseDesign);
    
    /**
     * 更新课题信息
     * 
     * @param courseDesign 课题信息
     * @return 是否成功
     */
    boolean update(CourseDesign courseDesign);
    
    /**
     * 根据ID删除课题
     * 
     * @param cdId 课题ID
     * @return 是否成功
     */
    boolean deleteById(Integer cdId);
}

