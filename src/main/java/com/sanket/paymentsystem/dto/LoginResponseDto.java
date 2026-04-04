package com.sanket.paymentsystem.dto;

import lombok.Data;

@Data
public class LoginResponseDto {
    private String accessToken;
    private UserResponseDto user;
}