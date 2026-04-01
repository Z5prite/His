package com.neutech.his.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentItem {
    private Long id;
    private Long paymentId;
    private String itemType;
    private Long itemId;
    private String itemName;
    private BigDecimal amount;
    private LocalDateTime createTime;
}