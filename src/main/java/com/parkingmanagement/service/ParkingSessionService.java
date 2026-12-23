package com.parkingmanagement.service;

import com.parkingmanagement.model.ParkingSession;
import com.parkingmanagement.model.Space;
import com.parkingmanagement.model.Vehicle;
import com.parkingmanagement.repository.ParkingSessionRepository;
import com.parkingmanagement.repository.SpaceRepository;
import com.parkingmanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;


import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingSessionService {

    private final ParkingSessionRepository sessionRepository;
    private final SpaceRepository spaceRepository;
    private final VehicleRepository vehicleRepository;

    public ParkingSessionService(
            ParkingSessionRepository sessionRepository,
            SpaceRepository spaceRepository,
            VehicleRepository vehicleRepository) {

        this.sessionRepository = sessionRepository;
        this.spaceRepository = spaceRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // Start a parking session
    public ParkingSession startSession(Long sessionId, Long vehicleId, Long spaceId) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        Space space = spaceRepository.findById(spaceId)
                .orElseThrow(() -> new RuntimeException("Parking space not found"));

        if (space.isOccupied()) {
            throw new RuntimeException("Parking space is already occupied");
        }

        boolean activeSessionExists = sessionRepository.findActiveSessions()
                .stream()
                .anyMatch(session ->
                        session.getVehicle().getId().equals(vehicleId));

        if (activeSessionExists) {
            throw new RuntimeException("Vehicle already has an active parking session");
        }

        space.setOccupied(true);
        spaceRepository.save(space);

        ParkingSession session = new ParkingSession(
                sessionId,
                vehicle,
                space,
                LocalDateTime.now()
        );

        return sessionRepository.save(session);
    }

    // End a parking session
    public ParkingSession endSession(Long sessionId) {

        ParkingSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Parking session not found"));

        if (!session.isActive()) {
            throw new RuntimeException("Parking session has already ended");
        }

        LocalDateTime endTime = LocalDateTime.now();

        session.setEndTime(endTime);

        long hours = Math.max(
                1,
                Duration.between(session.getStartTime(), endTime).toHours()
        );

        session.setTotalCharge(
                java.math.BigDecimal.valueOf(hours * 100L)
        );
        session.getSpace().setOccupied(false);
        spaceRepository.save(session.getSpace());

        return sessionRepository.save(session);
    }

    public List<ParkingSession> getAllSessions() {
        return sessionRepository.findAll();
    }

    public ParkingSession getSessionById(Long id) {
        return sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking session not found"));
    }
}
