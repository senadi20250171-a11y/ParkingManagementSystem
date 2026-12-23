package com.parkingmanagement.repository;

import com.parkingmanagement.model.CarPark;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCarParkRepository implements CarParkRepository {

    private final Map<Long, CarPark> carParks = new HashMap<>();

    @Override
    public CarPark save(CarPark carPark) {
        carParks.put(carPark.getId(), carPark);
        return carPark;
    }

    @Override
    public List<CarPark> findAll() {
        return new ArrayList<>(carParks.values());
    }

    @Override
    public Optional<CarPark> findById(Long id) {
        return Optional.ofNullable(carParks.get(id));
    }

    @Override
    public void deleteById(Long id) {
        carParks.remove(id);
    }
}