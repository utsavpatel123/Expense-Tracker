package com.expensetracker.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class GetVarifyOtpDetails {
    
    @NotBlank(message = "OTP digit 1 is required")
    @Pattern(regexp = "\\d", message = "Must be a single digit")
    private String otpNumber1;

    @NotBlank(message = "OTP digit 2 is required")
    @Pattern(regexp = "\\d", message = "Must be a single digit")
    private String otpNumber2;

    @NotBlank(message = "OTP digit 3 is required")
    @Pattern(regexp = "\\d", message = "Must be a single digit")
    private String otpNumber3;

    @NotBlank(message = "OTP digit 4 is required")
    @Pattern(regexp = "\\d", message = "Must be a single digit")
    private String otpNumber4;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
}
