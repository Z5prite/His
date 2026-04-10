package com.neutech.his.mapper;

import com.neutech.his.entity.SystemParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemParamMapper {
    
    // 新增系统参数
    int insert(SystemParam systemParam);
    
    // 根据ID删除系统参数
    int deleteById(@Param("id") Long id);
    
    // 根据参数键删除系统参数
    int deleteByKey(@Param("paramKey") String paramKey);
    
    // 更新系统参数
    int update(SystemParam systemParam);
    
    // 根据ID查询系统参数
    SystemParam selectById(@Param("id") Long id);
    
    // 根据参数键查询系统参数
    SystemParam selectByKey(@Param("paramKey") String paramKey);
    
    // 查询所有系统参数
    List<SystemParam> selectAll();
    
    // 批量插入或更新系统参数
    int batchInsertOrUpdate(@Param("params") List<SystemParam> params);
    
    // 查询所有系统参数键值对
    List<Map<String, Object>> selectAllKeyValues();
}
