package com.sanket.paymentsystem.service;

import com.sanket.paymentsystem.dto.LoginRequestDto;
import com.sanket.paymentsystem.dto.LoginResponseDto;
import com.sanket.paymentsystem.dto.SignupRequestDto;
import com.sanket.paymentsystem.dto.UserResponseDto;
import com.sanket.paymentsystem.exception.InvalidPasswordException;
import com.sanket.paymentsystem.mapper.UserMapper;
import com.sanket.paymentsystem.model.User;
import com.sanket.paymentsystem.repository.UserRepository;
import com.sanket.paymentsystem.security.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final WalletService walletService;

    @Transactional
    public UserResponseDto signup(SignupRequestDto request) {
        User user=User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
        walletService.createWallet(user);
        return UserMapper.toDTO(user);
    }

    public LoginResponseDto login(LoginRequestDto request) {
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new EntityNotFoundException("User not found"));

        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())) {
            throw new InvalidPasswordException("Password is wrong");
        }

        String accessToken = jwtUtil.generateToken(user.getEmail());

        UserResponseDto userResponseDto = UserMapper.toDTO(user);
        LoginResponseDto dto = new LoginResponseDto();
        dto.setAccessToken(accessToken);
        dto.setUser(userResponseDto);
        return dto;
    }
}