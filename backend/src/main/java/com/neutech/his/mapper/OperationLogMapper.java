package com.neutech.his.mapper;

import com.neutech.his.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OperationLogMapper {
    
    // 新增操作日志
    int insert(OperationLog operationLog);
    
    // 根据ID删除操作日志
    int deleteById(@Param("id") Long id);
    
    // 批量删除操作日志
    int batchDelete(@Param("ids") List<Long> ids);
    
    // 清空所有操作日志
    int deleteAll();
    
    // 根据ID查询操作日志
    OperationLog selectById(@Param("id") Long id);
    
    // 分页查询操作日志
    List<OperationLog> selectByPage(
            @Param("keyword") String keyword,
            @Param("type") String type,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    
    // 查询操作日志总数
    int count(
            @Param("keyword") String keyword,
            @Param("type") String type,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );
}
