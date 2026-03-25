package com.sanket.paymentsystem.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
public class WalletRequestDto {
    @NotNull
    @PositiveOrZero
    private Double balance;
}