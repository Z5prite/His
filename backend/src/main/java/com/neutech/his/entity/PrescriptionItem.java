package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PrescriptionItem {
    private Long id;
    private Long prescriptionId;
    private Long medicineId;
    private Integer quantity;
    private String dosage;
    private BigDecimal amount;
    private LocalDateTime createTime;
    
    private String medicineName;
    private String specification;
}