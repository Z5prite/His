package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Payment {
    private Long id;
    private String paymentNo;
    private Long patientId;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal changeAmount;
    private String paymentMethod;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    private String patientName;
}