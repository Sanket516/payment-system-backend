package com.sanket.paymentsystem.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class WalletResponseDto {
  private double balance;
  private LocalDateTime createdAt;
}
