package com.neutech.his.mapper;

import com.neutech.his.entity.Payment;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PaymentMapper {
    
    int insert(Payment payment);
    
    int update(Payment payment);
    
    int deleteById(Long id);
    
    Payment selectById(Long id);
    
    List<Payment> selectByPatientId(Long patientId);
    
    Payment selectByPaymentNo(String paymentNo);
}