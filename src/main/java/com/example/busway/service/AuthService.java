package com.example.busway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.busway.Exception.DuplicateResourceException;
import com.example.busway.model.Users;
import com.example.busway.repo.UserRepo;

@Service
public class AuthService {

    @Autowired
    private UserRepo repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private OtpService otpService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    public void signup(String username, String email, String phone, String password) {

    	String passwordRegex =
    	        "^(?=.*[a-z])" +        
    	        "(?=.*[A-Z])" +        
    	        "(?=.*\\d)" +          
    	        "(?=.*[@$!%*?&])" +    
    	        "[A-Za-z\\d@$!%*?&]{8,}$";  

    	if (!password.matches(passwordRegex)) {
    	    throw new IllegalArgumentException(
    	        "Password must be 8+ chars with uppercase, lowercase, number, and special character"
    	    );
    	}
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format");
        }

        if (!phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits");
        }

        if (repo.findByEmailId(email) != null) {
            throw new DuplicateResourceException("Email already registered");
        }

        if (repo.findByPhoneNo(phone) != null) {
            throw new DuplicateResourceException("Phone number already registered");
        }

        Users user = new Users();
        user.setUsername(username);
        user.setEmailId(email);
        user.setPhoneNo(phone);
        user.setPassword(encoder.encode(password));

        repo.save(user);
    }


    public String loginWithEmailPassword(String email, String password) {

        Users user = repo.findByEmailId(email);

        if (user == null || !encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(user.getId());
    }

    public void sendEmailOtp(String email) {

        Users user = repo.findByEmailId(email);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        String otp = otpService.generateOtp();
        user.setOtp(otp);
        user.setOtpExpiry(otpService.expiryTime());

        repo.save(user);
        emailService.sendOtp(email, otp);
    }

    public void sendPhoneOtp(String phone) {

        Users user = repo.findByPhoneNo(phone);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        String otp = otpService.generateOtp();
        user.setOtp(otp);
        user.setOtpExpiry(otpService.expiryTime());

        repo.save(user);
        smsService.sendOtp(phone, otp);
    }

    public String verifyOtp(String value, String otp) {

        Users user = value.contains("@")
                ? repo.findByEmailId(value)
                : repo.findByPhoneNo(value);

        if (user == null ||
            user.getOtp() == null ||
            !otp.equals(user.getOtp()) ||
            user.getOtpExpiry() < System.currentTimeMillis()) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        user.setOtp(null);
        user.setOtpExpiry(0);
        repo.save(user);

        return jwtService.generateToken(user.getId());
    }

    public void resetPassword(String email, String otp, String newPassword) {

        Users user = repo.findByEmailId(email);

        if (user == null ||
            user.getOtp() == null ||
            !otp.equals(user.getOtp()) ||
            user.getOtpExpiry() < System.currentTimeMillis()) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        user.setPassword(encoder.encode(newPassword));
        user.setOtp(null);
        user.setOtpExpiry(0);

        repo.save(user);
    }
}
