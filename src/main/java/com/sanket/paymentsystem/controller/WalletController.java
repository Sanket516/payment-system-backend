package com.sanket.paymentsystem.controller;

import com.sanket.paymentsystem.dto.ApiResponse;
import com.sanket.paymentsystem.dto.WalletRequestDto;
import com.sanket.paymentsystem.dto.WalletResponseDto;
import com.sanket.paymentsystem.service.WalletService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/balance")
    public ResponseEntity<ApiResponse<WalletResponseDto>> getBalance() {
        String email=(String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        WalletResponseDto walletResponseDto = walletService.getBalance(email);
        return ResponseEntity.ok(new ApiResponse<>("Wallet balance fetched successfully", walletResponseDto));
    }

    @PatchMapping("/balance")
    public ResponseEntity<ApiResponse<WalletResponseDto>> updateBalance(@Valid @RequestBody WalletRequestDto request) {
        String email=(String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        WalletResponseDto wallet = walletService.updateBalance(email, request.getBalance());
        return ResponseEntity.ok(new ApiResponse<>("Balance updated successfully", wallet));
    }
}