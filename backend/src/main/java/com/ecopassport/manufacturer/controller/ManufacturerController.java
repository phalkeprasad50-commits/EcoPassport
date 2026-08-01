package com.ecopassport.manufacturer.controller;

import com.ecopassport.common.response.ApiResponse;
import com.ecopassport.manufacturer.dto.request.CreateManufacturerRequest;
import com.ecopassport.manufacturer.dto.response.ManufacturerResponse;
import com.ecopassport.manufacturer.service.ManufacturerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/manufacturers")
@RequiredArgsConstructor
public class ManufacturerController {

    private final ManufacturerService manufacturerService;

    @PostMapping
    public ApiResponse<ManufacturerResponse> createManufacturer(
            @Valid @RequestBody CreateManufacturerRequest request) {

        return manufacturerService.createManufacturer(request);
    }
}