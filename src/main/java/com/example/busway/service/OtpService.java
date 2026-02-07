package com.example.busway.service;

import org.springframework.stereotype.Service;

@Service
public class OtpService {

    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 9000) + 1000);
    }

    public long expiryTime() {
        return System.currentTimeMillis() + (5 * 60 * 1000); // 5 mins
    }
}
