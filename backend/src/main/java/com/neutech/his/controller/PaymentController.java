package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Payment;
import com.neutech.his.entity.PaymentItem;
import com.neutech.his.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/add")
    public Result<Payment> addPayment(@RequestBody Payment payment) {
        return Result.success(paymentService.addPayment(payment));
    }

    @PostMapping("/update")
    public Result<Payment> updatePayment(@RequestBody Payment payment) {
        return Result.success(paymentService.updatePayment(payment));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deletePayment(@PathVariable Long id) {
        return Result.success(paymentService.deletePayment(id));
    }

    @GetMapping("/get/{id}")
    public Result<Payment> getPaymentById(@PathVariable Long id) {
        return Result.success(paymentService.getPaymentById(id));
    }

    @GetMapping("/getByNo/{paymentNo}")
    public Result<Payment> getPaymentByPaymentNo(@PathVariable String paymentNo) {
        return Result.success(paymentService.getPaymentByPaymentNo(paymentNo));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Payment>> getPaymentsByPatientId(@PathVariable Long patientId) {
        return Result.success(paymentService.getPaymentsByPatientId(patientId));
    }

    @PostMapping("/addItem")
    public Result<PaymentItem> addPaymentItem(@RequestBody PaymentItem item) {
        return Result.success(paymentService.addPaymentItem(item));
    }

    @GetMapping("/items/{paymentId}")
    public Result<List<PaymentItem>> getPaymentItems(@PathVariable Long paymentId) {
        return Result.success(paymentService.getPaymentItems(paymentId));
    }
}