package com.neutech.his.service;

import com.neutech.his.entity.Permission;

import java.util.List;

public interface PermissionService {
    
    // 新增权限
    void add(Permission permission);
    
    // 删除权限
    void delete(Long id);
    
    // 更新权限
    void update(Permission permission);
    
    // 根据ID查询权限
    Permission getById(Long id);
    
    // 查询所有权限
    List<Permission> getAll();
    
    // 根据父权限ID查询子权限
    List<Permission> getByParentId(Long parentId);
    
    // 查询根权限
    List<Permission> getRootPermissions();
    
    // 构建权限树
    List<Permission> buildPermissionTree();
    
    // 分页查询权限
    List<Permission> getByPage(String keyword, int page, int pageSize);
    
    // 查询权限总数
    int getCount(String keyword);
    
    // 更新权限状态
    void updateStatus(Long id, Integer status);
    
    // 根据角色ID查询权限
    List<Permission> getByRoleId(Long roleId);
}