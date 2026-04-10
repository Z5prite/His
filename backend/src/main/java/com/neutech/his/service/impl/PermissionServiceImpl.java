package com.neutech.his.service.impl;

import com.neutech.his.entity.Permission;
import com.neutech.his.mapper.PermissionMapper;
import com.neutech.his.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {
    
    @Autowired
    private PermissionMapper permissionMapper;
    
    @Override
    public void add(Permission permission) {
        permissionMapper.insert(permission);
    }
    
    @Override
    public void delete(Long id) {
        permissionMapper.deleteById(id);
    }
    
    @Override
    public void update(Permission permission) {
        permissionMapper.update(permission);
    }
    
    @Override
    public Permission getById(Long id) {
        return permissionMapper.selectById(id);
    }
    
    @Override
    public List<Permission> getAll() {
        return permissionMapper.selectAll();
    }
    
    @Override
    public List<Permission> getByParentId(Long parentId) {
        return permissionMapper.selectByParentId(parentId);
    }
    
    @Override
    public List<Permission> getRootPermissions() {
        return permissionMapper.selectRootPermissions();
    }
    
    @Override
    public List<Permission> buildPermissionTree() {
        List<Permission> rootPermissions = getRootPermissions();
        for (Permission root : rootPermissions) {
            buildTree(root);
        }
        return rootPermissions;
    }
    
    private void buildTree(Permission parent) {
        List<Permission> children = getByParentId(parent.getId());
        if (children != null && !children.isEmpty()) {
            parent.setChildren(children);
            parent.setLeaf(false);
            for (Permission child : children) {
                buildTree(child);
            }
        } else {
            parent.setLeaf(true);
        }
    }
    
    @Override
    public List<Permission> getByPage(String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return permissionMapper.selectByPage(keyword, offset, pageSize);
    }
    
    @Override
    public int getCount(String keyword) {
        return permissionMapper.count(keyword);
    }
    
    @Override
    public void updateStatus(Long id, Integer status) {
        permissionMapper.updateStatus(id, status);
    }
    
    @Override
    public List<Permission> getByRoleId(Long roleId) {
        return permissionMapper.selectByRoleId(roleId);
    }
}