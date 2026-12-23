
package com.parkingmanagement.service;

import com.parkingmanagement.model.ParkingSession;
import com.parkingmanagement.model.Space;
import com.parkingmanagement.model.Vehicle;
import com.parkingmanagement.repository.ParkingSessionRepository;
import com.parkingmanagement.repository.SpaceRepository;
import com.parkingmanagement.repository.VehicleRepository;
import com.parkingmanagement.rule.ParkingPenaltyRule;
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
    private final ParkingPenaltyRule parkingPenaltyRule;

    // Constructor injection
    public ParkingSessionService(
            ParkingSessionRepository sessionRepository,
            SpaceRepository spaceRepository,
            VehicleRepository vehicleRepository,
            ParkingPenaltyRule parkingPenaltyRule) {

        this.sessionRepository = sessionRepository;
        this.spaceRepository = spaceRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingPenaltyRule = parkingPenaltyRule;
    }

    // Start a parking session
    public ParkingSession startSession(
            Long sessionId,
            Long vehicleId,
            Long spaceId) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        Space space = spaceRepository.findById(spaceId)
                .orElseThrow(() ->
                        new RuntimeException("Parking space not found"));

        // Check whether the parking space is occupied
        if (space.isOccupied()) {
            throw new RuntimeException(
                    "Parking space is already occupied");
        }

        // Check whether the vehicle already has an active session
        boolean activeSessionExists =
                sessionRepository.findActiveSessions()
                        .stream()
                        .anyMatch(session ->
                                session.getVehicle().getId()
                                        .equals(vehicleId));

        if (activeSessionExists) {
            throw new RuntimeException(
                    "Vehicle already has an active parking session");
        }

        // Mark parking space as occupied
        space.setOccupied(true);
        spaceRepository.save(space);

        // Create new parking session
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
                .orElseThrow(() ->
                        new RuntimeException(
                                "Parking session not found"));

        if (!session.isActive()) {
            throw new RuntimeException(
                    "Parking session has already ended");
        }

        LocalDateTime endTime = LocalDateTime.now();

        session.setEndTime(endTime);

        // Calculate parking duration
        Duration parkingDuration =
                Duration.between(session.getStartTime(), endTime);

        // Calculate parking hours (minimum one hour)
        long hours = Math.max(
                1,
                parkingDuration.toHours()
        );

        // Normal parking charge: Rs. 100 per hour
        BigDecimal hourlyRate = BigDecimal.valueOf(100);

        BigDecimal parkingCharge = hourlyRate.multiply(
                BigDecimal.valueOf(hours)
        );

        // Calculate overstay penalty using Variant C rule
        BigDecimal penalty =
                parkingPenaltyRule.calculatePenalty(parkingDuration);

        // Calculate final parking charge
        BigDecimal totalCharge = parkingCharge.add(penalty);

        session.setTotalCharge(totalCharge);

        // Release parking space
        session.getSpace().setOccupied(false);
        spaceRepository.save(session.getSpace());

        return sessionRepository.save(session);
    }

    // Get all parking sessions
    public List<ParkingSession> getAllSessions() {

        return sessionRepository.findAll();
    }

    // Get parking session by ID
    public ParkingSession getSessionById(Long id) {

        return sessionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Parking session not found"));
    }
}

