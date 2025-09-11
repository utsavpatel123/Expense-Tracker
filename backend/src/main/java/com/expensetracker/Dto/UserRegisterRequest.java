package com.expensetracker.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterRequest {


    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 100, message = "Username must be between 3 and 100 characters")
    private String name;


    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Invalid email format")
    private String email;


    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters")
    // At least 1 uppercase, 1 lowercase, 1 digit, 1 special char
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$",
        message = "Password must contain uppercase, lowercase, digit, and special character"
    )
    private String password;


  @NotBlank(message = "Country Code is required")
    @Pattern(
        regexp = "^\\+[1-9]\\d{0,3}$", 
        message = "Country Code must be in format like +1, +91, +44"
    )
    private String countryCode;


    @NotBlank(message = "Phone number is required")
    @Pattern(
        regexp = "^[0-9]{5,15}$", 
        message = "Phone number must contain 5 to 15 digits"
    )
    private String phone;
    
}
