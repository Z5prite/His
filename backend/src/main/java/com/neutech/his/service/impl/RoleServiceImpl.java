package com.neutech.his.service.impl;

import com.neutech.his.entity.Role;
import com.neutech.his.mapper.RoleMapper;
import com.neutech.his.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    
    @Autowired
    private RoleMapper roleMapper;
    
    @Override
    public void add(Role role) {
        roleMapper.insert(role);
    }
    
    @Override
    public void delete(Long id) {
        roleMapper.deleteById(id);
    }
    
    @Override
    public void update(Role role) {
        roleMapper.update(role);
    }
    
    @Override
    public Role getById(Long id) {
        return roleMapper.selectById(id);
    }
    
    @Override
    public List<Role> getAll() {
        return roleMapper.selectAll();
    }
    
    @Override
    public List<Role> getByPage(String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return roleMapper.selectByPage(keyword, offset, pageSize);
    }
    
    @Override
    public int getCount(String keyword) {
        return roleMapper.count(keyword);
    }
    
    @Override
    public void updateStatus(Long id, Integer status) {
        roleMapper.updateStatus(id, status);
    }
}