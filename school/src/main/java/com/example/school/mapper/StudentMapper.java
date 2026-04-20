package com.example.school.mapper;

import com.example.school.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 学生Mapper接口
 * 提供学生相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface StudentMapper {
    
    /**
     * 根据学号查询学生
     * 
     * @param studentId 学生学号
     * @return 学生信息
     */
    Student selectById(@Param("studentId") String studentId);
    
    /**
     * 查询所有学生
     * 
     * @return 学生列表
     */
    List<Student> selectAll();
    
    /**
     * 根据条件查询学生（支持模糊查询）
     * 
     * @param studentId 学号（可选）
     * @param realName 姓名（可选）
     * @param major 专业（可选）
     * @return 学生列表
     */
    List<Student> selectByCondition(@Param("studentId") String studentId, 
                                    @Param("realName") String realName,
                                    @Param("major") String major);
    
    /**
     * 插入学生
     * 
     * @param student 学生信息
     * @return 影响行数
     */
    int insert(Student student);
    
    /**
     * 更新学生信息
     * 
     * @param student 学生信息
     * @return 影响行数
     */
    int update(Student student);
    
    /**
     * 根据学号删除学生
     * 
     * @param studentId 学生学号
     * @return 影响行数
     */
    int deleteById(@Param("studentId") String studentId);
}

