package com.expensetracker.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GetLoginDetails {
        
@Email(message = "Invalid email format")
@NotBlank(message = "Email is required")    
private String email;

@Size(min = 8, message = "Password must be at least 8 characters")
@NotBlank(message = "Password is required")
private String password;

}
