package com.sanket.paymentsystem.service;

import com.sanket.paymentsystem.dto.WalletResponseDto;
import com.sanket.paymentsystem.mapper.WalletMapper;
import com.sanket.paymentsystem.model.User;
import com.sanket.paymentsystem.model.Wallet;
import com.sanket.paymentsystem.repository.UserRepository;
import com.sanket.paymentsystem.repository.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    @Transactional
    Wallet createWallet(User user) {
        Wallet wallet = Wallet.builder()
                .user(user)
                .balance(100.0)
                .build();
        return walletRepository.save(wallet);
    }

    @Transactional
    public WalletResponseDto getBalance(String email) {
        User user=userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + email));

        Wallet wallet=walletRepository.findByUser(user)
                .orElseThrow(()->new EntityNotFoundException("Wallet not found for user: " + email));

        return WalletMapper.toDTO(wallet);
    }

    @Transactional
    public WalletResponseDto updateBalance(String email, double balance) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Wallet wallet=walletRepository.findByUser(user)
                .orElseThrow(()->new EntityNotFoundException("Wallet not found"));

        wallet.setBalance(balance);
        walletRepository.save(wallet);
        return WalletMapper.toDTO(wallet);
    }
}