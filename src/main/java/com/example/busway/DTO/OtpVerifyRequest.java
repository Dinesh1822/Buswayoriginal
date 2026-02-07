package com.example.busway.DTO;

public class OtpVerifyRequest {

    private String value;
    private String otp;

    public OtpVerifyRequest() {}

    public String getValue() {
        return value;
    }
 
    public void setValue(String value) {
        this.value = value;
    }

    public String getOtp() {
        return otp;
    }
 
    public void setOtp(String otp) {
        this.otp = otp;
    }
}
