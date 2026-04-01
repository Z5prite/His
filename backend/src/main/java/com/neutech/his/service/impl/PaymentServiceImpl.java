package com.neutech.his.service.impl;

import com.neutech.his.entity.Payment;
import com.neutech.his.entity.PaymentItem;
import com.neutech.his.mapper.PaymentMapper;
import com.neutech.his.mapper.PaymentItemMapper;
import com.neutech.his.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentMapper paymentMapper;

    @Autowired
    private PaymentItemMapper paymentItemMapper;

    @Override
    @Transactional
    public Payment addPayment(Payment payment) {
        if (payment.getPaymentNo() == null || payment.getPaymentNo().isEmpty()) {
            String paymentNo = "PAY" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            payment.setPaymentNo(paymentNo);
        }
        if (payment.getStatus() == null) {
            payment.setStatus(1);
        }
        if (payment.getPaidAmount() == null) {
            payment.setPaidAmount(BigDecimal.ZERO);
        }
        if (payment.getChangeAmount() == null) {
            payment.setChangeAmount(BigDecimal.ZERO);
        }
        payment.setCreateTime(LocalDateTime.now());
        payment.setUpdateTime(LocalDateTime.now());
        paymentMapper.insert(payment);
        return paymentMapper.selectById(payment.getId());
    }

    @Override
    @Transactional
    public Payment updatePayment(Payment payment) {
        payment.setUpdateTime(LocalDateTime.now());
        paymentMapper.update(payment);
        return paymentMapper.selectById(payment.getId());
    }

    @Override
    @Transactional
    public boolean deletePayment(Long id) {
        return paymentMapper.deleteById(id) > 0;
    }

    @Override
    public Payment getPaymentById(Long id) {
        return paymentMapper.selectById(id);
    }

    @Override
    public List<Payment> getPaymentsByPatientId(Long patientId) {
        return paymentMapper.selectByPatientId(patientId);
    }

    @Override
    public Payment getPaymentByPaymentNo(String paymentNo) {
        return paymentMapper.selectByPaymentNo(paymentNo);
    }

    @Override
    @Transactional
    public PaymentItem addPaymentItem(PaymentItem item) {
        item.setCreateTime(LocalDateTime.now());
        paymentItemMapper.insert(item);
        return item;
    }

    @Override
    public List<PaymentItem> getPaymentItems(Long paymentId) {
        return paymentItemMapper.selectByPaymentId(paymentId);
    }
}