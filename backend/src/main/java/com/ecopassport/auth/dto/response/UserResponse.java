package com.ecopassport.auth.dto.response;

import com.ecopassport.common.enums.Role;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserResponse {

    private UUID id;
    private String fullName;
    private String email;
    private Role role;
}