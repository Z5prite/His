package com.neutech.his.entity;

import lombok.Data;

import java.util.List;

@Data
public class Permission {
    
    private Long id;
    private String permissionName;
    private String permissionCode;
    private Long parentId;
    private String type;
    private String path;
    private String icon;
    private Integer sort;
    private Integer status;
    private String createTime;
    private String updateTime;
    
    // 用于前端展示的字段
    private String name;
    private List<Permission> children;
    private boolean isLeaf;
    
    // 重命名方法，保持与前端兼容
    public String getName() {
        return permissionName;
    }
    
    public void setName(String name) {
        this.permissionName = name;
    }
}