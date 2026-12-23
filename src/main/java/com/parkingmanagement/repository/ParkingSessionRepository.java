package com.parkingmanagement.repository;

import com.parkingmanagement.model.ParkingSession;
import java.util.List;
import java.util.Optional;

public interface ParkingSessionRepository {

    ParkingSession save(ParkingSession session);

    List<ParkingSession> findAll();

    Optional<ParkingSession> findById(Long id);

    List<ParkingSession> findByVehicleId(Long vehicleId);

    List<ParkingSession> findActiveSessions();

    void deleteById(Long id);
}