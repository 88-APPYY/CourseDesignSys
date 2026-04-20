package com.example.school.mapper;

import com.example.school.entity.CourseDesign;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 课程设计课题Mapper接口
 * 提供课程设计课题相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface CourseDesignMapper {
    
    /**
     * 根据ID查询课题
     * 
     * @param cdId 课题ID
     * @return 课题信息
     */
    CourseDesign selectById(@Param("cdId") Integer cdId);
    
    /**
     * 查询所有课题（包含关联信息）
     * 
     * @return 课题列表
     */
    List<CourseDesign> selectAll();
    
    /**
     * 根据条件查询课题
     * 
     * @param cdName 课题名称（可选）
     * @param guideTeacherId 指导教师工号（可选）
     * @param status 状态（可选）
     * @return 课题列表
     */
    List<CourseDesign> selectByCondition(@Param("cdName") String cdName,
                                         @Param("guideTeacherId") String guideTeacherId,
                                         @Param("status") Integer status);
    
    /**
     * 插入课题
     * 
     * @param courseDesign 课题信息
     * @return 影响行数
     */
    int insert(CourseDesign courseDesign);
    
    /**
     * 更新课题信息
     * 
     * @param courseDesign 课题信息
     * @return 影响行数
     */
    int update(CourseDesign courseDesign);
    
    /**
     * 根据ID删除课题
     * 
     * @param cdId 课题ID
     * @return 影响行数
     */
    int deleteById(@Param("cdId") Integer cdId);
}

