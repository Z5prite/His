package com.neutech.his.service;

import com.neutech.his.entity.Role;

import java.util.List;

public interface RoleService {
    
    // 新增角色
    void add(Role role);
    
    // 删除角色
    void delete(Long id);
    
    // 更新角色
    void update(Role role);
    
    // 根据ID查询角色
    Role getById(Long id);
    
    // 查询所有角色
    List<Role> getAll();
    
    // 分页查询角色
    List<Role> getByPage(String keyword, int page, int pageSize);
    
    // 查询角色总数
    int getCount(String keyword);
    
    // 更新角色状态
    void updateStatus(Long id, Integer status);
}