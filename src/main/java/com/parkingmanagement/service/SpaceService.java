
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.Space;
import com.parkingmanagement.repository.SpaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpaceService {

    private final SpaceRepository spaceRepository;

    public SpaceService(SpaceRepository spaceRepository) {
        this.spaceRepository = spaceRepository;
    }

    // Create a parking space
    public Space createSpace(Space space) {
        return spaceRepository.save(space);
    }

    // Get all parking spaces
    public List<Space> getAllSpaces() {
        return spaceRepository.findAll();
    }

    // Get a parking space by ID
    public Space getSpaceById(Long id) {
        return spaceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parking space not found with ID: " + id));
    }

    // Delete a parking space
    public void deleteSpace(Long id) {
        getSpaceById(id);
        spaceRepository.deleteById(id);
    }
}
