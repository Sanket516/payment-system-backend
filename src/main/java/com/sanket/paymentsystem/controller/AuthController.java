package com.sanket.paymentsystem.controller;

import com.sanket.paymentsystem.dto.LoginRequestDto;
import com.sanket.paymentsystem.dto.SignupRequestDto;
import com.sanket.paymentsystem.model.User;
import com.sanket.paymentsystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public User signup(@Valid @RequestBody SignupRequestDto request) {
        return authService.signup(request);
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequestDto request) {
        return authService.login(request);
    }
}