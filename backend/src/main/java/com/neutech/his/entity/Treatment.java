package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Treatment {
    private Long id;
    private String treatmentNo;
    private Long recordId;
    private Long patientId;
    private Long doctorId;
    private String treatmentName;
    private BigDecimal treatmentFee;
    private Integer status;
    private String result;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
}