package com.parkingmanagement.repository;

import com.parkingmanagement.model.Space;
import java.util.List;
import java.util.Optional;

public interface SpaceRepository {

    Space save(Space space);

    List<Space> findAll();

    Optional<Space> findById(Long id);

    void deleteById(Long id);
}