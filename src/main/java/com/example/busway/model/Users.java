package com.example.busway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "email_id", nullable = false, unique = true)
    private String emailId;

    @Column(name = "phone_no", nullable = false, unique = true)
    private String phoneNo;

    @Column(nullable = false)
    private String password;

    private String otp;

    private long otpExpiry;

    public Users() {}

    // getters & setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
 
    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmailId() {
        return emailId;
    }
 
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPhoneNo() {
        return phoneNo;
    }
 
    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }

    public String getOtp() {
        return otp;
    }
 
    public void setOtp(String otp) {
        this.otp = otp;
    }

    public long getOtpExpiry() {
        return otpExpiry;
    }
 
    public void setOtpExpiry(long otpExpiry) {
        this.otpExpiry = otpExpiry;
    }
}
