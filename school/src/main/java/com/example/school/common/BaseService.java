package com.example.school.common;

import java.util.List;

/**
 * 基础服务接口
 * 提供通用的CRUD操作
 * 
 * @param <T> 实体类型
 * @param <ID> 主键类型
 * @author system
 */
public interface BaseService<T, ID> {
    
    /**
     * 根据ID查询实体
     */
    T getById(ID id);
    
    /**
     * 查询所有实体
     */
    List<T> getAll();
    
    /**
     * 新增实体
     */
    boolean add(T entity);
    
    /**
     * 更新实体
     */
    boolean update(T entity);
    
    /**
     * 根据ID删除实体
     */
    boolean deleteById(ID id);
}