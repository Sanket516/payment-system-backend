package com.sanket.paymentsystem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
public class TransactionRequestDto {

    @NotNull
    private String receiverEmail;

    @NotNull
    private double amount;

    @NotNull
    private String idempotencyKey;
}