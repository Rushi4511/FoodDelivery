package com.fooddelivery.paymentservice.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {

    // HARDCODED DUMMY KEYS FOR TESTING (Replace with your actual keys from Razorpay
    // Dashboard)
    private String keyId = "rzp_test_1DP5mmOlF5G5ag"; // Example format
    private String keySecret = "DUMMY_SECRET_KEY";

    @Bean
    public RazorpayClient razorpayClient() throws RazorpayException {
        return new RazorpayClient(keyId, keySecret);
    }
}
