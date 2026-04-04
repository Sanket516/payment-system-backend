package com.sanket.paymentsystem.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDto {
  private Long id;
  private String name;
  private String email;
  private LocalDateTime createdAt;
}