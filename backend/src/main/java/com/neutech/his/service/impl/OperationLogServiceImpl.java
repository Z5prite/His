package com.neutech.his.service.impl;

import com.neutech.his.entity.OperationLog;
import com.neutech.his.mapper.OperationLogMapper;
import com.neutech.his.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperationLogServiceImpl implements OperationLogService {
    
    @Autowired
    private OperationLogMapper operationLogMapper;
    
    @Override
    public void add(OperationLog operationLog) {
        operationLogMapper.insert(operationLog);
    }
    
    @Override
    public void delete(Long id) {
        operationLogMapper.deleteById(id);
    }
    
    @Override
    public void batchDelete(List<Long> ids) {
        operationLogMapper.batchDelete(ids);
    }
    
    @Override
    public void cleanLogs() {
        operationLogMapper.deleteAll();
    }
    
    @Override
    public OperationLog getById(Long id) {
        return operationLogMapper.selectById(id);
    }
    
    @Override
    public List<OperationLog> getByPage(String keyword, String type, String startDate, String endDate, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return operationLogMapper.selectByPage(keyword, type, startDate, endDate, offset, pageSize);
    }
    
    @Override
    public int getCount(String keyword, String type, String startDate, String endDate) {
        return operationLogMapper.count(keyword, type, startDate, endDate);
    }
}
