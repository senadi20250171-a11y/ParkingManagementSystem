
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.CarPark;
import com.parkingmanagement.repository.CarParkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarParkService {

    private final CarParkRepository carParkRepository;

    public CarParkService(CarParkRepository carParkRepository) {
        this.carParkRepository = carParkRepository;
    }

    // Create a new car park
    public CarPark createCarPark(CarPark carPark) {
        return carParkRepository.save(carPark);
    }

    // Get all car parks
    public List<CarPark> getAllCarParks() {
        return carParkRepository.findAll();
    }

    // Get a car park by ID
    public CarPark getCarParkById(Long id) {
        return carParkRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Car park not found with ID: " + id));
    }

    // Delete a car park
    public void deleteCarPark(Long id) {
        getCarParkById(id);
        carParkRepository.deleteById(id);
    }
}
