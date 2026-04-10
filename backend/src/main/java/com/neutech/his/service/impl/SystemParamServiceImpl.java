package com.neutech.his.service.impl;

import com.neutech.his.entity.SystemParam;
import com.neutech.his.mapper.SystemParamMapper;
import com.neutech.his.service.SystemParamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SystemParamServiceImpl implements SystemParamService {
    
    @Autowired
    private SystemParamMapper systemParamMapper;
    
    @Override
    public void add(SystemParam systemParam) {
        systemParamMapper.insert(systemParam);
    }
    
    @Override
    public void delete(Long id) {
        systemParamMapper.deleteById(id);
    }
    
    @Override
    public void update(SystemParam systemParam) {
        systemParamMapper.update(systemParam);
    }
    
    @Override
    public SystemParam getById(Long id) {
        return systemParamMapper.selectById(id);
    }
    
    @Override
    public SystemParam getByKey(String paramKey) {
        return systemParamMapper.selectByKey(paramKey);
    }
    
    @Override
    public List<SystemParam> getAll() {
        return systemParamMapper.selectAll();
    }
    
    @Override
    public Map<String, Object> getAllParams() {
        List<Map<String, Object>> keyValues = systemParamMapper.selectAllKeyValues();
        Map<String, Object> params = new HashMap<>();
        
        for (Map<String, Object> keyValue : keyValues) {
            String key = (String) keyValue.get("key");
            String value = (String) keyValue.get("value");
            
            // 尝试转换类型
            try {
                if (value.equals("true") || value.equals("false")) {
                    params.put(key, Boolean.parseBoolean(value));
                } else if (value.matches("\\d+")) {
                    params.put(key, Integer.parseInt(value));
                } else if (value.matches("\\d+\\.\\d+")) {
                    params.put(key, Double.parseDouble(value));
                } else {
                    params.put(key, value);
                }
            } catch (Exception e) {
                params.put(key, value);
            }
        }
        
        return params;
    }
    
    @Override
    public void updateParams(Map<String, Object> params) {
        List<SystemParam> systemParams = new ArrayList<>();
        
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            SystemParam systemParam = new SystemParam();
            systemParam.setParamKey(entry.getKey());
            systemParam.setParamValue(entry.getValue().toString());
            systemParam.setStatus(1);
            systemParams.add(systemParam);
        }
        
        systemParamMapper.batchInsertOrUpdate(systemParams);
    }
}
