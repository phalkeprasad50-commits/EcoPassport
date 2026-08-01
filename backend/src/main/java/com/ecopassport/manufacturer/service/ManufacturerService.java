package com.ecopassport.manufacturer.service;

import com.ecopassport.common.response.ApiResponse;
import com.ecopassport.manufacturer.dto.request.CreateManufacturerRequest;
import com.ecopassport.manufacturer.dto.response.ManufacturerResponse;

public interface ManufacturerService {

    ApiResponse<ManufacturerResponse> createManufacturer(
            CreateManufacturerRequest request);

}