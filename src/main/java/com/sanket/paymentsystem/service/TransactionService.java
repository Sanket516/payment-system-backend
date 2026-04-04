package com.sanket.paymentsystem.service;

import com.sanket.paymentsystem.dto.TransactionRequestDto;
import com.sanket.paymentsystem.dto.TransactionResponseDto;
import com.sanket.paymentsystem.mapper.TransactionMapper;
import com.sanket.paymentsystem.model.*;
import com.sanket.paymentsystem.repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public TransactionResponseDto transfer(String senderEmail, TransactionRequestDto request) {
        Transaction existing = transactionRepository
                .findByIdempotencyKey(request.getIdempotencyKey())
                .orElse(null);
    
        if (existing != null) {
            return TransactionMapper.toDTO(existing);
        }
    
        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() -> new EntityNotFoundException("Sender not found"));
    
        User receiver = userRepository.findByEmail(request.getReceiverEmail())
                .orElseThrow(() -> new EntityNotFoundException("Receiver not found"));
    
        if (sender.getId().equals(receiver.getId())) {
            throw new IllegalArgumentException("Cannot transfer to self");
        }
    
        Wallet senderWallet = walletRepository.findByUser(sender)
                .orElseThrow(() -> new EntityNotFoundException("Sender wallet not found"));
    
        Wallet receiverWallet = walletRepository.findByUser(receiver)
                .orElseThrow(() -> new EntityNotFoundException("Receiver wallet not found"));
    
        if (senderWallet.getBalance() < request.getAmount()) {
            throw new IllegalArgumentException("Insufficient balance");
        }
    
        senderWallet.setBalance(senderWallet.getBalance() - request.getAmount());
        receiverWallet.setBalance(receiverWallet.getBalance() + request.getAmount());
    
        Transaction tx = Transaction.builder()
                .sender(sender)
                .receiver(receiver)
                .amount(request.getAmount())
                .status(Transaction.Status.SUCCESS)
                .idempotencyKey(request.getIdempotencyKey())
                .build();
    
        transactionRepository.save(tx);
    
        return TransactionMapper.toDTO(tx);
    }

    public List<TransactionResponseDto> getAllTransactionsByEmail(String senderEmail) {
        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() -> new EntityNotFoundException("sender not found"));
        
        return transactionRepository.findBySender(sender)
                .stream()
                .map(TransactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionResponseDto> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(TransactionMapper::toDTO)
                .collect(Collectors.toList());
    }
}