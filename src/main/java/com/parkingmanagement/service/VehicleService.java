
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.Vehicle;
import com.parkingmanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Register a vehicle
    public Vehicle registerVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Find vehicle by ID
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vehicle not found with ID: " + id));
    }

    // Find vehicle by registration number
    public Vehicle getVehicleByRegistrationNumber(String registrationNumber) {
        return vehicleRepository.findByRegistrationNumber(registrationNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vehicle not found: " + registrationNumber));
    }

    // Delete vehicle
    public void deleteVehicle(Long id) {
        getVehicleById(id);
        vehicleRepository.deleteById(id);
    }
}
