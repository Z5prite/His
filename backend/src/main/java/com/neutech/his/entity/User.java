package com.neutech.his.entity;

import lombok.Data;

@Data
public class User {

    private Long id;
    private String username;
    private String password;
    private String captcha;
    private String role;
    private Integer status;
    private String createTime;
    private String updateTime;
}
