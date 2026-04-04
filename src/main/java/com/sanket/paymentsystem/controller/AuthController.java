package com.sanket.paymentsystem.controller;

import com.sanket.paymentsystem.dto.*;
import com.sanket.paymentsystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserResponseDto>> signup(@Valid @RequestBody SignupRequestDto request) {
        UserResponseDto dto = authService.signup(request);
        return ResponseEntity.ok(new ApiResponse<>("User signup successfully done", dto));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@Valid @RequestBody LoginRequestDto request) {
        LoginResponseDto dto = authService.login(request);
        return ResponseEntity.ok(new ApiResponse<>("Logged in successfully", dto));
    }
}