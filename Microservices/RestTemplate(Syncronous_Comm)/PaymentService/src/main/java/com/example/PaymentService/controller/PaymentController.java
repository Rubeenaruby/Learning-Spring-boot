package com.example.PaymentService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @GetMapping("/{orderId}")
    public String getPayment(@PathVariable Long orderId){
        return "Payment Successful for order: "+orderId;
    }
}
