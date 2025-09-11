package com.expensetracker.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GetCategoryDetails {

    private Long id;    
    
    @NotBlank(message = "Category name cannot be empty")
    @Size(min = 2, max = 50, message = "Category name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Category type is required")
    @Size(max = 20, message = "Category type must be at most 50 characters")
    private String type;

}
