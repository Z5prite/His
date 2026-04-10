package com.neutech.his.mapper;

import com.neutech.his.entity.AuditLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AuditLogMapper {
    
    // 新增审计日志
    int insert(AuditLog auditLog);
    
    // 根据ID删除审计日志
    int deleteById(@Param("id") Long id);
    
    // 批量删除审计日志
    int batchDelete(@Param("ids") List<Long> ids);
    
    // 清空所有审计日志
    int deleteAll();
    
    // 根据ID查询审计日志
    AuditLog selectById(@Param("id") Long id);
    
    // 分页查询审计日志
    List<AuditLog> selectByPage(
            @Param("keyword") String keyword,
            @Param("module") String module,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    
    // 查询审计日志总数
    int count(
            @Param("keyword") String keyword,
            @Param("module") String module,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );
}
