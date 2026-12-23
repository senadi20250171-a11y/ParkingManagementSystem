
package com.parkingmanagement.controller;

import com.parkingmanagement.model.Vehicle;
import com.parkingmanagement.service.VehicleService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    // Constructor injection
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Register a new vehicle
    @PostMapping
    public ResponseEntity<Vehicle> registerVehicle(
            @RequestBody Vehicle vehicle) {

        Vehicle savedVehicle =
                vehicleService.registerVehicle(vehicle);

        return new ResponseEntity<>(
                savedVehicle, HttpStatus.CREATED);
    }

    // Get all vehicles
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {

        return ResponseEntity.ok(
                vehicleService.getAllVehicles());
    }

    // Get vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                vehicleService.getVehicleById(id));
    }

    // Get vehicle by registration number
    @GetMapping("/registration/{registrationNumber}")
    public ResponseEntity<Vehicle> getVehicleByRegistrationNumber(
            @PathVariable String registrationNumber) {

        return ResponseEntity.ok(
                vehicleService.getVehicleByRegistrationNumber(
                        registrationNumber));
    }

    // Delete vehicle by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(
            @PathVariable Long id) {

        vehicleService.deleteVehicle(id);

        return ResponseEntity.noContent().build();
    }
}
