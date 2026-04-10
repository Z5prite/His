package com.neutech.his.mapper;

import com.neutech.his.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    
    // 新增用户
    int insert(User user);
    
    // 根据ID删除用户
    int deleteById(@Param("id") Long id);
    
    // 更新用户信息
    int update(User user);
    
    // 根据ID查询用户
    User selectById(@Param("id") Long id);
    
    // 根据用户名查询用户
    User selectByUsername(@Param("username") String username);
    
    // 查询所有用户
    List<User> selectAll();
    
    // 分页查询用户
    List<User> selectByPage(
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    
    // 查询用户总数
    int count(@Param("keyword") String keyword);
    
    // 更新用户状态
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}