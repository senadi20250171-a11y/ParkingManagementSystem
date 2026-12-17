
package com.parkingmanagement.repository;

import com.parkingmanagement.model.CarPark;
import java.util.List;
import java.util.Optional;

public interface CarParkRepository {

    CarPark save(CarPark carPark);

    List<CarPark> findAll();

    Optional<CarPark> findById(Long id);

    void deleteById(Long id);
}
