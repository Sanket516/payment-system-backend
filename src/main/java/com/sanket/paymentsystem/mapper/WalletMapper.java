package com.sanket.paymentsystem.mapper;

import com.sanket.paymentsystem.dto.WalletResponseDto;
import com.sanket.paymentsystem.model.Wallet;

public class WalletMapper {
  public static WalletResponseDto toDTO(Wallet wallet) {
    WalletResponseDto dto = new WalletResponseDto();
    dto.setBalance(wallet.getBalance());
    dto.setCreatedAt(wallet.getCreatedAt());
    return dto;
  }
}