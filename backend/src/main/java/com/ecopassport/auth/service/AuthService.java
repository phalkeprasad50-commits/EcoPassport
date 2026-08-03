package com.ecopassport.auth.service;

import com.ecopassport.auth.dto.request.RegisterRequest;
import com.ecopassport.auth.dto.response.UserResponse;
import com.ecopassport.common.response.ApiResponse;

public interface AuthService {

    ApiResponse<UserResponse> register(RegisterRequest request);
}