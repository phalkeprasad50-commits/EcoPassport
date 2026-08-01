package com.ecopassport.manufacturer.mapper;

import com.ecopassport.common.enums.VerificationStatus;
import com.ecopassport.manufacturer.dto.request.CreateManufacturerRequest;
import com.ecopassport.manufacturer.dto.response.ManufacturerResponse;
import com.ecopassport.manufacturer.entity.Manufacturer;
import org.springframework.stereotype.Component;

@Component

public class ManufacturerMapper {

    public Manufacturer toEntity(CreateManufacturerRequest request) {

        return Manufacturer.builder()
                .name(request.getName())
                .registrationNumber(request.getRegistrationNumber())
                .industry(request.getIndustry())
                .website(request.getWebsite())
                .email(request.getEmail())
                .phone(request.getPhone())
                .country(request.getCountry())
                .verificationStatus(VerificationStatus.PENDING)
                .build();
    }

    public ManufacturerResponse toResponse(Manufacturer manufacturer) {

        return ManufacturerResponse.builder()
                .id(manufacturer.getId())
                .name(manufacturer.getName())
                .registrationNumber(manufacturer.getRegistrationNumber())
                .industry(manufacturer.getIndustry())
                .website(manufacturer.getWebsite())
                .email(manufacturer.getEmail())
                .phone(manufacturer.getPhone())
                .country(manufacturer.getCountry())
                .verificationStatus(manufacturer.getVerificationStatus())
                .createdAt(manufacturer.getCreatedAt())
                .updatedAt(manufacturer.getUpdatedAt())
                .build();
    }
}