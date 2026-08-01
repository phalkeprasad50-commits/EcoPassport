package com.ecopassport.manufacturer.dto.response;

import com.ecopassport.common.enums.VerificationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class ManufacturerResponse {

    private UUID id;

    private String name;

    private String registrationNumber;

    private String industry;

    private String website;

    private String email;

    private String phone;

    private String country;

    private VerificationStatus verificationStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}