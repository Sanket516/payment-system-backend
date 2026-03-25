package com.sanket.paymentsystem.mapper;

import com.sanket.paymentsystem.dto.TransactionResponseDto;
import com.sanket.paymentsystem.model.Transaction;

public class TransactionMapper {
    public static TransactionResponseDto toDTO(Transaction tx) {
        TransactionResponseDto dto = new TransactionResponseDto();
        dto.setId(tx.getId());
        dto.setSenderEmail(tx.getSender().getEmail());
        dto.setReceiverEmail(tx.getReceiver().getEmail());
        dto.setAmount(tx.getAmount());
        dto.setCreatedAt(tx.getCreatedAt());
        return dto;
    }
}