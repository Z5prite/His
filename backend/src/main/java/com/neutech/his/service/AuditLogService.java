package com.neutech.his.service;

import com.neutech.his.entity.AuditLog;

import java.util.List;

public interface AuditLogService {
    
    // 新增审计日志
    void add(AuditLog auditLog);
    
    // 删除审计日志
    void delete(Long id);
    
    // 批量删除审计日志
    void batchDelete(List<Long> ids);
    
    // 清空所有审计日志
    void cleanAudit();
    
    // 根据ID查询审计日志
    AuditLog getById(Long id);
    
    // 分页查询审计日志
    List<AuditLog> getByPage(String keyword, String module, String startDate, String endDate, int page, int pageSize);
    
    // 查询审计日志总数
    int getCount(String keyword, String module, String startDate, String endDate);
}
