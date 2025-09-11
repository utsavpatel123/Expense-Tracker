package com.expensetracker.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GetPasswordDetails {

    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "New Password is required")
    private String newPassword;

    @NotBlank(message = "Confirm Password is required")
    private String confirmPassword;

}
