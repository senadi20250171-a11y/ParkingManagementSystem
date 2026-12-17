package com.parkingmanagement.repository;

import com.parkingmanagement.model.Vehicle;
import java.util.List;
import java.util.Optional;

public interface VehicleRepository {

    Vehicle save(Vehicle vehicle);

    List<Vehicle> findAll();

    Optional<Vehicle> findById(Long id);

    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

    void deleteById(Long id);
}
