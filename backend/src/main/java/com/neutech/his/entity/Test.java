package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Test {
    private Long id;
    private String testNo;
    private Long recordId;
    private Long patientId;
    private Long doctorId;
    private String testName;
    private BigDecimal testFee;
    private Integer status;
    private String result;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
}