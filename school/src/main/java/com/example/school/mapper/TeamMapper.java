package com.example.school.mapper;

import com.example.school.entity.Team;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 小组Mapper接口
 * 提供小组相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface TeamMapper {
    
    /**
     * 根据ID查询小组
     * 
     * @param teamId 小组ID
     * @return 小组信息
     */
    Team selectById(@Param("teamId") Integer teamId);
    
    /**
     * 查询所有小组（包含关联信息）
     * 
     * @return 小组列表
     */
    List<Team> selectAll();
    
    /**
     * 根据组长学号查询小组
     * 
     * @param leaderStudentId 组长学号
     * @return 小组信息
     */
    Team selectByLeaderId(@Param("leaderStudentId") String leaderStudentId);
    
    /**
     * 根据条件查询小组
     * 
     * @param teamName 小组名称（可选）
     * @param leaderStudentId 组长学号（可选）
     * @param status 状态（可选）
     * @return 小组列表
     */
    List<Team> selectByCondition(@Param("teamName") String teamName,
                                  @Param("leaderStudentId") String leaderStudentId,
                                  @Param("status") Integer status);
    
    /**
     * 插入小组
     * 
     * @param team 小组信息
     * @return 影响行数
     */
    int insert(Team team);
    
    /**
     * 更新小组信息
     * 
     * @param team 小组信息
     * @return 影响行数
     */
    int update(Team team);
    
    /**
     * 根据ID删除小组
     * 
     * @param teamId 小组ID
     * @return 影响行数
     */
    int deleteById(@Param("teamId") Integer teamId);
    
    /**
     * 更新小组当前成员数
     * 
     * @param teamId 小组ID
     * @param memberNum 成员数
     * @return 影响行数
     */
    int updateMemberNum(@Param("teamId") Integer teamId, @Param("memberNum") Integer memberNum);
}


