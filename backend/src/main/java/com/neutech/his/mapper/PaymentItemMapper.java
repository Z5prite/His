package com.neutech.his.mapper;

import com.neutech.his.entity.PaymentItem;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PaymentItemMapper {
    
    int insert(PaymentItem paymentItem);
    
    List<PaymentItem> selectByPaymentId(Long paymentId);
}