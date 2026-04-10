package com.neutech.his.service;

import com.neutech.his.entity.User;

import java.util.List;

public interface UserService {
    
    // 新增用户
    void add(User user);
    
    // 删除用户
    void delete(Long id);
    
    // 更新用户
    void update(User user);
    
    // 根据ID查询用户
    User getById(Long id);
    
    // 根据用户名查询用户
    User getByUsername(String username);
    
    // 查询所有用户
    List<User> getAll();
    
    // 分页查询用户
    List<User> getByPage(String keyword, int page, int pageSize);
    
    // 查询用户总数
    int getCount(String keyword);
    
    // 更新用户状态
    void updateStatus(Long id, Integer status);
}