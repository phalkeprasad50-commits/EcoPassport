package com.ecopassport.manufacturer.repository;

import com.ecopassport.manufacturer.entity.Manufacturer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ManufacturerRepository extends JpaRepository<Manufacturer, UUID> {

    Optional<Manufacturer> findByRegistrationNumber(String registrationNumber);

    Optional<Manufacturer> findByEmail(String email);

    boolean existsByRegistrationNumber(String registrationNumber);

    boolean existsByEmail(String email);

}