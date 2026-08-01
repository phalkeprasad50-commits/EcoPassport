package com.ecopassport.manufacturer.service.impl;

import com.ecopassport.common.exception.DuplicateResourceException;
import com.ecopassport.common.response.ApiResponse;
import com.ecopassport.manufacturer.dto.request.CreateManufacturerRequest;
import com.ecopassport.manufacturer.dto.response.ManufacturerResponse;
import com.ecopassport.manufacturer.entity.Manufacturer;
import com.ecopassport.manufacturer.mapper.ManufacturerMapper;
import com.ecopassport.manufacturer.repository.ManufacturerRepository;
import com.ecopassport.manufacturer.service.ManufacturerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ManufacturerServiceImpl implements ManufacturerService {

    private final ManufacturerRepository manufacturerRepository;
    private final ManufacturerMapper manufacturerMapper;

    @Override
    public ApiResponse<ManufacturerResponse> createManufacturer(CreateManufacturerRequest request) {

        // Check if email already exists
        if (manufacturerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        // Check if registration number already exists
        if (manufacturerRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new DuplicateResourceException("Registration number already exists.");
        }

        // Convert DTO to Entity
        Manufacturer manufacturer = manufacturerMapper.toEntity(request);

        // Save entity
        Manufacturer savedManufacturer = manufacturerRepository.save(manufacturer);

        // Convert Entity to Response DTO
        ManufacturerResponse response = manufacturerMapper.toResponse(savedManufacturer);

        // Return success response
        return ApiResponse.success(
                "Manufacturer created successfully.",
                response
        );
    }
}