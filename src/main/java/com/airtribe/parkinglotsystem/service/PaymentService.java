package com.airtribe.parkinglotsystem.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public void processPayment(double amount) {

        // For now simulate payment
        System.out.println("Payment successful: ₹" + amount);

        // Later integrate Razorpay/Stripe etc.
    }
}
