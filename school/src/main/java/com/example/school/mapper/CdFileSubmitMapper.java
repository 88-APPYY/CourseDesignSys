package com.example.school.mapper;

import com.example.school.entity.CdFileSubmit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 课程设计文件提交Mapper接口
 * 提供文件提交相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface CdFileSubmitMapper {
    
    /**
     * 根据ID查询文件提交记录
     * 
     * @param fileId 文件ID
     * @return 文件提交记录
     */
    CdFileSubmit selectById(@Param("fileId") Integer fileId);
    
    /**
     * 查询所有文件提交记录（包含关联信息）
     * 
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> selectAll();
    
    /**
     * 根据小组ID查询文件提交记录
     * 
     * @param teamId 小组ID
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> selectByTeamId(@Param("teamId") Integer teamId);
    
    /**
     * 根据课题ID查询文件提交记录
     * 
     * @param cdId 课题ID
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> selectByCdId(@Param("cdId") Integer cdId);
    
    /**
     * 根据条件查询文件提交记录
     * 
     * @param teamId 小组ID（可选）
     * @param cdId 课题ID（可选）
     * @param auditStatus 审核状态（可选）
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> selectByCondition(@Param("teamId") Integer teamId,
                                         @Param("cdId") Integer cdId,
                                         @Param("auditStatus") Integer auditStatus);
    
    /**
     * 插入文件提交记录
     * 
     * @param fileSubmit 文件提交记录
     * @return 影响行数
     */
    int insert(CdFileSubmit fileSubmit);
    
    /**
     * 更新文件提交记录
     * 
     * @param fileSubmit 文件提交记录
     * @return 影响行数
     */
    int update(CdFileSubmit fileSubmit);
    
    /**
     * 根据ID删除文件提交记录
     * 
     * @param fileId 文件ID
     * @return 影响行数
     */
    int deleteById(@Param("fileId") Integer fileId);
}


