package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Inspection {
    private Long id;
    private String inspectionNo;
    private Long recordId;
    private Long patientId;
    private Long doctorId;
    private String inspectionName;
    private BigDecimal inspectionFee;
    private Integer status;
    private String result;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
}