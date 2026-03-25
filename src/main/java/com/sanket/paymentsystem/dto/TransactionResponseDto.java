package com.sanket.paymentsystem.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionResponseDto {
    private Long id;
    private String senderEmail;
    private String receiverEmail;
    private Double amount;
    private LocalDateTime createdAt;
}