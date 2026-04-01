package com.neutech.his.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Department {
    private Long id;
    private String deptName;
    private String deptCode;
    private String deptType;
    private String location;
    private String phone;
    private String description;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}