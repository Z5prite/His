package com.neutech.his.service;

import com.neutech.his.entity.OperationLog;

import java.util.List;

public interface OperationLogService {
    
    // 新增操作日志
    void add(OperationLog operationLog);
    
    // 删除操作日志
    void delete(Long id);
    
    // 批量删除操作日志
    void batchDelete(List<Long> ids);
    
    // 清空所有操作日志
    void cleanLogs();
    
    // 根据ID查询操作日志
    OperationLog getById(Long id);
    
    // 分页查询操作日志
    List<OperationLog> getByPage(String keyword, String type, String startDate, String endDate, int page, int pageSize);
    
    // 查询操作日志总数
    int getCount(String keyword, String type, String startDate, String endDate);
}
