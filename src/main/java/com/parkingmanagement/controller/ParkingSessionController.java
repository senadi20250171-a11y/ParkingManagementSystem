
package com.parkingmanagement.controller;

import com.parkingmanagement.model.ParkingSession;
import com.parkingmanagement.service.ParkingSessionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking-sessions")
public class ParkingSessionController {

    private final ParkingSessionService parkingSessionService;

    // Constructor injection
    public ParkingSessionController(
            ParkingSessionService parkingSessionService) {

        this.parkingSessionService = parkingSessionService;
    }

    // Start a new parking session
    @PostMapping("/start")
    public ResponseEntity<ParkingSession> startSession(
            @RequestParam Long sessionId,
            @RequestParam Long vehicleId,
            @RequestParam Long spaceId) {

        ParkingSession session =
                parkingSessionService.startSession(
                        sessionId,
                        vehicleId,
                        spaceId);

        return new ResponseEntity<>(
                session, HttpStatus.CREATED);
    }

    // End an active parking session
    @PutMapping("/{sessionId}/end")
    public ResponseEntity<ParkingSession> endSession(
            @PathVariable Long sessionId) {

        ParkingSession session =
                parkingSessionService.endSession(sessionId);

        return ResponseEntity.ok(session);
    }

    // Get all parking sessions
    @GetMapping
    public ResponseEntity<List<ParkingSession>> getAllSessions() {

        return ResponseEntity.ok(
                parkingSessionService.getAllSessions());
    }

    // Get parking session by ID
    @GetMapping("/{id}")
    public ResponseEntity<ParkingSession> getSessionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                parkingSessionService.getSessionById(id));
    }
}
