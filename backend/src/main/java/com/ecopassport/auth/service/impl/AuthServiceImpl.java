package com.ecopassport.auth.service.impl;

import com.ecopassport.auth.dto.request.RegisterRequest;
import com.ecopassport.auth.dto.response.UserResponse;
import com.ecopassport.auth.entity.User;
import com.ecopassport.auth.repo.UserRepository;
import com.ecopassport.auth.service.AuthService;
import com.ecopassport.common.enums.Role;
import com.ecopassport.common.exception.DuplicateResourceException;
import com.ecopassport.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse<UserResponse> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.User)
                .enabled(true)
                .build();

        User savedUser = userRepository.save(user);

        UserResponse response = UserResponse.builder()
                .id(savedUser.getId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();

        return ApiResponse.success(
                "User registered successfully.",
                response
        );
    }
}