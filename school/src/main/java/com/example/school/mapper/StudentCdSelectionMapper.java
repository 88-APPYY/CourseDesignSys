package com.example.school.mapper;

import com.example.school.entity.StudentCdSelection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 学生选题关联Mapper接口
 * 提供学生选题相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface StudentCdSelectionMapper {
    
    /**
     * 根据ID查询选题记录
     * 
     * @param selectionId 选题记录ID
     * @return 选题记录
     */
    StudentCdSelection selectById(@Param("selectionId") Integer selectionId);
    
    /**
     * 查询所有选题记录（包含关联信息）
     * 
     * @return 选题记录列表
     */
    List<StudentCdSelection> selectAll();
    
    /**
     * 根据小组ID查询选题记录
     * 
     * @param teamId 小组ID
     * @return 选题记录列表
     */
    List<StudentCdSelection> selectByTeamId(@Param("teamId") Integer teamId);
    
    /**
     * 根据课题ID查询选题记录
     * 
     * @param cdId 课题ID
     * @return 选题记录列表
     */
    List<StudentCdSelection> selectByCdId(@Param("cdId") Integer cdId);
    
    /**
     * 根据条件查询选题记录
     * 
     * @param teamId 小组ID（可选）
     * @param cdId 课题ID（可选）
     * @param submitStatus 提交状态（可选）
     * @return 选题记录列表
     */
    List<StudentCdSelection> selectByCondition(@Param("teamId") Integer teamId,
                                                @Param("cdId") Integer cdId,
                                                @Param("submitStatus") Integer submitStatus);
    
    /**
     * 插入选题记录
     * 
     * @param selection 选题记录
     * @return 影响行数
     */
    int insert(StudentCdSelection selection);
    
    /**
     * 更新选题记录
     * 
     * @param selection 选题记录
     * @return 影响行数
     */
    int update(StudentCdSelection selection);
    
    /**
     * 根据ID删除选题记录
     * 
     * @param selectionId 选题记录ID
     * @return 影响行数
     */
    int deleteById(@Param("selectionId") Integer selectionId);
    
    /**
     * 统计某个课题的已选人数
     * 
     * @param cdId 课题ID
     * @return 已选人数
     */
    int countByCdId(@Param("cdId") Integer cdId);
}

