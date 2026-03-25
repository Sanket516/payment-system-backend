package com.sanket.paymentsystem.service;

import com.sanket.paymentsystem.dto.LoginRequestDto;
import com.sanket.paymentsystem.dto.SignupRequestDto;
import com.sanket.paymentsystem.model.User;
import com.sanket.paymentsystem.model.Wallet;
import com.sanket.paymentsystem.repository.UserRepository;
import com.sanket.paymentsystem.repository.WalletRepository;
import com.sanket.paymentsystem.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final WalletRepository walletRepository;

    public User signup(SignupRequestDto request) {

        User user=User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);

        Wallet wallet=Wallet.builder()
                .user(user)
                .balance(100.0)
                .build();

        walletRepository.save(wallet);

        return user;
    }

    public String login(LoginRequestDto request) {
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new RuntimeException("User not found"));

        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}