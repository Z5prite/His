package com.neutech.his.service;

import com.neutech.his.entity.SystemParam;

import java.util.List;
import java.util.Map;

public interface SystemParamService {
    
    // 新增系统参数
    void add(SystemParam systemParam);
    
    // 删除系统参数
    void delete(Long id);
    
    // 更新系统参数
    void update(SystemParam systemParam);
    
    // 根据ID查询系统参数
    SystemParam getById(Long id);
    
    // 根据参数键查询系统参数
    SystemParam getByKey(String paramKey);
    
    // 查询所有系统参数
    List<SystemParam> getAll();
    
    // 获取所有系统参数键值对
    Map<String, Object> getAllParams();
    
    // 批量更新系统参数
    void updateParams(Map<String, Object> params);
}
