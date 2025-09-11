package com.expensetracker.Dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GetAccountDetails {

    private Long id;

    @NotBlank(message = "Account name is required")
    @Size(min = 2, max = 50, message = "Account name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Account type is required")
    @Size(min = 2, max = 20, message = "Account type must be between 2 and 20 characters")
    private String type;

    @DecimalMin(value = "0.0", inclusive = true, message = "Balance cannot be negative")
    @Digits(integer = 12, fraction = 2, message = "Balance must be a valid amount with up to 2 decimal places")
    private BigDecimal balance;

    
}
