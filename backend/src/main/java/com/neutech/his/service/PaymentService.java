package com.neutech.his.service;

import com.neutech.his.entity.Payment;
import com.neutech.his.entity.PaymentItem;
import java.util.List;

public interface PaymentService {
    
    Payment addPayment(Payment payment);
    
    Payment updatePayment(Payment payment);
    
    boolean deletePayment(Long id);
    
    Payment getPaymentById(Long id);
    
    List<Payment> getPaymentsByPatientId(Long patientId);
    
    Payment getPaymentByPaymentNo(String paymentNo);
    
    PaymentItem addPaymentItem(PaymentItem item);
    
    List<PaymentItem> getPaymentItems(Long paymentId);
}