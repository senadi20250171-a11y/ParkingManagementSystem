
package com.parkingmanagement.controller;

import com.parkingmanagement.model.CarPark;
import com.parkingmanagement.service.CarParkService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/car-parks")
public class CarParkController {

    private final CarParkService carParkService;

    // Constructor injection
    public CarParkController(CarParkService carParkService) {
        this.carParkService = carParkService;
    }

    // Create a new car park
    @PostMapping
    public ResponseEntity<CarPark> createCarPark(
            @RequestBody CarPark carPark) {

        CarPark savedCarPark =
                carParkService.createCarPark(carPark);

        return new ResponseEntity<>(
                savedCarPark, HttpStatus.CREATED);
    }

    // Get all car parks
    @GetMapping
    public ResponseEntity<List<CarPark>> getAllCarParks() {

        return ResponseEntity.ok(
                carParkService.getAllCarParks());
    }

    // Get car park by ID
    @GetMapping("/{id}")
    public ResponseEntity<CarPark> getCarParkById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                carParkService.getCarParkById(id));
    }

    // Delete car park by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarPark(
            @PathVariable Long id) {

        carParkService.deleteCarPark(id);

        return ResponseEntity.noContent().build();
    }
}
