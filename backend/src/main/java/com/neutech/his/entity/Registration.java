package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Registration {
    private Long id;
    private String regNo;
    private Long patientId;
    private Long doctorId;
    private Long scheduleId;
    private Long deptId;
    private LocalDate regDate;
    private String timePeriod;
    private BigDecimal regFee;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
    private String doctorName;
    private String deptName;
}