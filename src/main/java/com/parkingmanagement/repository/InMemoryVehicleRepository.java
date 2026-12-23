package com.parkingmanagement.repository;

import com.parkingmanagement.model.Vehicle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;
@Repository
public class InMemoryVehicleRepository implements VehicleRepository {

    private final Map<Long, Vehicle> vehicles = new HashMap<>();

    @Override
    public Vehicle save(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        return Optional.ofNullable(vehicles.get(id));
    }

    @Override
    public Optional<Vehicle> findByRegistrationNumber(String registrationNumber) {
        return vehicles.values()
                .stream()
                .filter(vehicle -> vehicle.getRegistrationNumber()
                        .equalsIgnoreCase(registrationNumber))
                .findFirst();
    }

    @Override
    public void deleteById(Long id) {
        vehicles.remove(id);
    }
}