package com.parkingmanagement.repository;

import com.parkingmanagement.model.ParkingSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;
@Repository
public class InMemoryParkingSessionRepository implements ParkingSessionRepository {

    private final Map<Long, ParkingSession> sessions = new HashMap<>();

    @Override
    public ParkingSession save(ParkingSession session) {
        sessions.put(session.getId(), session);
        return session;
    }

    @Override
    public List<ParkingSession> findAll() {
        return new ArrayList<>(sessions.values());
    }

    @Override
    public Optional<ParkingSession> findById(Long id) {
        return Optional.ofNullable(sessions.get(id));
    }

    @Override
    public List<ParkingSession> findByVehicleId(Long vehicleId) {
        return sessions.values().stream()
                .filter(session -> session.getVehicle().getId().equals(vehicleId))
                .toList();
    }

    @Override
    public List<ParkingSession> findActiveSessions() {
        return sessions.values().stream()
                .filter(ParkingSession::isActive)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        sessions.remove(id);
    }
}