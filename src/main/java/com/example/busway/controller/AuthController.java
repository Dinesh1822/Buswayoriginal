package com.example.busway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.example.busway.DTO.*;
import com.example.busway.service.AuthService;
import com.example.busway.service.UserProfileService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserProfileService service;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignUpRequest request) {
        authService.signup(
                request.getUsername(),
                request.getEmail(),
                request.getPhone(),
                request.getPassword()
        );

        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login/email")
    public String loginWithEmail(@RequestBody LoginEmailRequest request) {
        return authService.loginWithEmailPassword(
                request.getEmail(),
                request.getPassword()
        );
    }

    @PostMapping("/login/email/otp")
    public void sendEmailOtp(@RequestBody EmailRequest request) {
        authService.sendEmailOtp(request.getEmail());
    }

    @PostMapping("/login/phone/otp")
    public void sendPhoneOtp(@RequestBody PhoneRequest request) {
        authService.sendPhoneOtp(request.getPhone());
    }

    @PostMapping("/login/otp/verify")
    public String verifyOtp(@RequestBody OtpVerifyRequest request) {
        return authService.verifyOtp(
                request.getValue(),
                request.getOtp()
        );
    }

    @PostMapping("/forgot-password")
    public void forgotPassword(@RequestBody EmailRequest request) {
        authService.sendEmailOtp(request.getEmail());
    }

    @PostMapping("/reset-password")
    public void resetPassword(@RequestBody ResetPasswordRequest request) {
        authService.resetPassword(
                request.getEmail(),
                request.getOtp(),
                request.getNewPassword()
        );
    }

    @PostMapping("/setup-profile")
    public ResponseEntity<String> setupProfile(@RequestBody SetupProfileRequest request) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(auth.getName());

        service.setupProfile(userId, request);

        return ResponseEntity.ok("Profile saved/updated successfully");
    }
}
