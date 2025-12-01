package com.example.paymentservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    // === Constructor Injection (active) ===
    private final PaymentService paymentService;

    @Autowired
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /*
    // === Field Injection ===
    @Autowired
    private PaymentService paymentService;
    */

    /*
    // === Setter Injection ===
    private PaymentService paymentService;

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    */

    public void placeOrder(String user, int amount) {
        paymentService.pay(user, amount);
    }
}
