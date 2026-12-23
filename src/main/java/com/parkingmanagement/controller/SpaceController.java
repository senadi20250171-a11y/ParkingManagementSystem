
package com.parkingmanagement.controller;

import com.parkingmanagement.model.Space;
import com.parkingmanagement.service.SpaceService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spaces")
public class SpaceController {

    private final SpaceService spaceService;

    // Constructor injection
    public SpaceController(SpaceService spaceService) {
        this.spaceService = spaceService;
    }

    // Create a new parking space
    @PostMapping
    public ResponseEntity<Space> createSpace(
            @RequestBody Space space) {

        Space savedSpace = spaceService.createSpace(space);

        return new ResponseEntity<>(
                savedSpace, HttpStatus.CREATED);
    }

    // Get all parking spaces
    @GetMapping
    public ResponseEntity<List<Space>> getAllSpaces() {

        return ResponseEntity.ok(
                spaceService.getAllSpaces());
    }

    // Get parking space by ID
    @GetMapping("/{id}")
    public ResponseEntity<Space> getSpaceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                spaceService.getSpaceById(id));
    }

    // Delete parking space by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpace(
            @PathVariable Long id) {

        spaceService.deleteSpace(id);

        return ResponseEntity.noContent().build();
    }
}
