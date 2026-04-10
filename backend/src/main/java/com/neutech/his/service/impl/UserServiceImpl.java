package com.neutech.his.service.impl;

import com.neutech.his.entity.User;
import com.neutech.his.mapper.UserMapper;
import com.neutech.his.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public void add(User user) {
        userMapper.insert(user);
    }
    
    @Override
    public void delete(Long id) {
        userMapper.deleteById(id);
    }
    
    @Override
    public void update(User user) {
        userMapper.update(user);
    }
    
    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }
    
    @Override
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    
    @Override
    public List<User> getAll() {
        return userMapper.selectAll();
    }
    
    @Override
    public List<User> getByPage(String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return userMapper.selectByPage(keyword, offset, pageSize);
    }
    
    @Override
    public int getCount(String keyword) {
        return userMapper.count(keyword);
    }
    
    @Override
    public void updateStatus(Long id, Integer status) {
        userMapper.updateStatus(id, status);
    }
}