package com.neutech.his.entity;

import lombok.Data;

@Data
public class User {

    private Long id;
    private String username;
    private String name;
    private String password;
    private String phone;
    private String email;
    private Integer roleId;
    private String roleName;
    private String captcha;
    private Integer status;
    private String createTime;
    private String updateTime;
}
