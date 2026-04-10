package com.neutech.his.mapper;

import com.neutech.his.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RoleMapper {
    
    // 新增角色
    int insert(Role role);
    
    // 根据ID删除角色
    int deleteById(@Param("id") Long id);
    
    // 更新角色信息
    int update(Role role);
    
    // 根据ID查询角色
    Role selectById(@Param("id") Long id);
    
    // 查询所有角色
    List<Role> selectAll();
    
    // 根据角色名称查询角色
    Role selectByName(@Param("roleName") String roleName);
    
    // 根据角色编码查询角色
    Role selectByCode(@Param("roleCode") String roleCode);
    
    // 分页查询角色
    List<Role> selectByPage(
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    
    // 查询角色总数
    int count(@Param("keyword") String keyword);
    
    // 更新角色状态
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}