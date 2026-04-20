package com.example.school.mapper;

import com.example.school.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 教师Mapper接口
 * 提供教师相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface TeacherMapper {
    
    /**
     * 根据工号查询教师
     * 
     * @param teacherId 教师工号
     * @return 教师信息
     */
    Teacher selectById(@Param("teacherId") String teacherId);
    
    /**
     * 查询所有教师
     * 
     * @return 教师列表
     */
    List<Teacher> selectAll();
    
    /**
     * 根据条件查询教师（支持模糊查询）
     * 
     * @param teacherId 工号（可选）
     * @param realName 姓名（可选）
     * @param department 院系（可选）
     * @return 教师列表
     */
    List<Teacher> selectByCondition(@Param("teacherId") String teacherId,
                                    @Param("realName") String realName,
                                    @Param("department") String department);
    
    /**
     * 插入教师
     * 
     * @param teacher 教师信息
     * @return 影响行数
     */
    int insert(Teacher teacher);
    
    /**
     * 更新教师信息
     * 
     * @param teacher 教师信息
     * @return 影响行数
     */
    int update(Teacher teacher);
    
    /**
     * 根据工号删除教师
     * 
     * @param teacherId 教师工号
     * @return 影响行数
     */
    int deleteById(@Param("teacherId") String teacherId);
}

