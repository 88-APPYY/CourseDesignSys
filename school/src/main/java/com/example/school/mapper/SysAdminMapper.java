package com.example.school.mapper;

import com.example.school.entity.SysAdmin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 管理员Mapper接口
 * 提供管理员相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface SysAdminMapper {
    
    /**
     * 根据ID查询管理员
     * 
     * @param id 管理员ID
     * @return 管理员信息
     */
    SysAdmin selectById(@Param("id") Integer id);
    
    /**
     * 根据用户名查询管理员
     * 
     * @param username 用户名
     * @return 管理员信息
     */
    SysAdmin selectByUsername(@Param("username") String username);
    
    /**
     * 查询所有管理员
     * 
     * @return 管理员列表
     */
    List<SysAdmin> selectAll();
    
    /**
     * 插入管理员
     * 
     * @param admin 管理员信息
     * @return 影响行数
     */
    int insert(SysAdmin admin);
    
    /**
     * 更新管理员信息
     * 
     * @param admin 管理员信息
     * @return 影响行数
     */
    int update(SysAdmin admin);
    
    /**
     * 根据ID删除管理员
     * 
     * @param id 管理员ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Integer id);
}

