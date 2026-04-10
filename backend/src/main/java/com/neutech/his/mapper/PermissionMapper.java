package com.neutech.his.mapper;

import com.neutech.his.entity.Permission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PermissionMapper {
    
    // 新增权限
    int insert(Permission permission);
    
    // 根据ID删除权限
    int deleteById(@Param("id") Long id);
    
    // 更新权限信息
    int update(Permission permission);
    
    // 根据ID查询权限
    Permission selectById(@Param("id") Long id);
    
    // 查询所有权限
    List<Permission> selectAll();
    
    // 根据父权限ID查询子权限
    List<Permission> selectByParentId(@Param("parentId") Long parentId);
    
    // 查询根权限（parentId为null的权限）
    List<Permission> selectRootPermissions();
    
    // 分页查询权限
    List<Permission> selectByPage(
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit
    );
    
    // 查询权限总数
    int count(@Param("keyword") String keyword);
    
    // 更新权限状态
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    // 根据角色ID查询权限
    List<Permission> selectByRoleId(@Param("roleId") Long roleId);
}