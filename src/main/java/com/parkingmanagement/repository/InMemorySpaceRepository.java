package com.parkingmanagement.repository;

import com.parkingmanagement.model.Space;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemorySpaceRepository implements SpaceRepository {

    private final Map<Long, Space> spaces = new HashMap<>();

    @Override
    public Space save(Space space) {
        spaces.put(space.getId(), space);
        return space;
    }

    @Override
    public List<Space> findAll() {
        return new ArrayList<>(spaces.values());
    }

    @Override
    public Optional<Space> findById(Long id) {
        return Optional.ofNullable(spaces.get(id));
    }

    @Override
    public void deleteById(Long id) {
        spaces.remove(id);
    }
}