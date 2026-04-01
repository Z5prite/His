package com.neutech.his.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Doctor {
    private Long id;
    private String doctorNo;
    private String name;
    private Integer gender;
    private Integer age;
    private String phone;
    private Long deptId;
    private String title;
    private String specialty;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String deptName;
}