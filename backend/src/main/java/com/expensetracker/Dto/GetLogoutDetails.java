package com.expensetracker.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GetLogoutDetails {

    @NotBlank(message = "accessToken is require")
    private String accessToken;

    @NotBlank(message = "refreshToken is require")
    private String refreshToken;
}
