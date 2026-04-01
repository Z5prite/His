package com.neutech.his.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Patient {
    private Long id;
    private String patientNo;
    private String name;
    private Integer gender;
    private Integer age;
    private String idCard;
    private String phone;
    private String address;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}