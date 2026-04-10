package com.neutech.his.entity;

import lombok.Data;

@Data
public class Role {
    
    private Long id;
    private String roleName;
    private String roleCode;
    private String description;
    private Integer status;
    private String createTime;
    private String updateTime;
}