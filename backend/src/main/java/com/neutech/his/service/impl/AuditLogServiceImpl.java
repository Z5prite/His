package com.neutech.his.service.impl;

import com.neutech.his.entity.AuditLog;
import com.neutech.his.mapper.AuditLogMapper;
import com.neutech.his.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditLogServiceImpl implements AuditLogService {
    
    @Autowired
    private AuditLogMapper auditLogMapper;
    
    @Override
    public void add(AuditLog auditLog) {
        auditLogMapper.insert(auditLog);
    }
    
    @Override
    public void delete(Long id) {
        auditLogMapper.deleteById(id);
    }
    
    @Override
    public void batchDelete(List<Long> ids) {
        auditLogMapper.batchDelete(ids);
    }
    
    @Override
    public void cleanAudit() {
        auditLogMapper.deleteAll();
    }
    
    @Override
    public AuditLog getById(Long id) {
        return auditLogMapper.selectById(id);
    }
    
    @Override
    public List<AuditLog> getByPage(String keyword, String module, String startDate, String endDate, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return auditLogMapper.selectByPage(keyword, module, startDate, endDate, offset, pageSize);
    }
    
    @Override
    public int getCount(String keyword, String module, String startDate, String endDate) {
        return auditLogMapper.count(keyword, module, startDate, endDate);
    }
}
