package com.sanket.paymentsystem.controller;

import com.sanket.paymentsystem.dto.ApiResponse;
import com.sanket.paymentsystem.dto.TransactionRequestDto;
import com.sanket.paymentsystem.dto.TransactionResponseDto;
import com.sanket.paymentsystem.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/mine")
    public ResponseEntity<ApiResponse<List<TransactionResponseDto>>> getAllTransactionsByEmail() {
        String senderEmail = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        var transactions = transactionService.getAllTransactionsByEmail(senderEmail);
        return ResponseEntity.ok(new ApiResponse<>("Your transactions fetched succesfully", transactions));
    }

    @GetMapping("all")
    public ResponseEntity<ApiResponse<List<TransactionResponseDto>>> getAllTransactions() {
        var transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(new ApiResponse<>("Transactions fetched successfully", transactions));
    }

    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<TransactionResponseDto>> transfer(@Valid @RequestBody TransactionRequestDto request) {
        String senderEmail = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        var transaction = transactionService.transfer(senderEmail, request);
        return ResponseEntity.ok(new ApiResponse<>("Transaction done successfully", transaction));
    }
}