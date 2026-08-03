package com.ecopassport.auth.controller;

import com.ecopassport.auth.dto.request.LoginRequest;
import com.ecopassport.auth.dto.request.RegisterRequest;
import com.ecopassport.auth.dto.response.AuthResponse;
import com.ecopassport.auth.dto.response.UserResponse;
import com.ecopassport.auth.service.AuthService;
import com.ecopassport.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class Authcontroller {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
}