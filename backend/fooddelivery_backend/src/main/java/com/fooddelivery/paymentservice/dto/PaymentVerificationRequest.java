package com.fooddelivery.paymentservice.dto;

import lombok.Data;

@Data
public class PaymentVerificationRequest {
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

    // Optional fields for persistence
    private String email;
    private Double amount;
}
