package com.parkingmanagement;
import com.parkingmanagement.model.*;
import com.parkingmanagement.repository.*;
import com.parkingmanagement.service.ParkingSessionService;
import com.parkingmanagement.rule.ParkingPenaltyRule;
import com.parkingmanagement.exception.ResourceConflictException;
import com.parkingmanagement.exception.ResourceNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ParkingSessionServiceTest {

    @Mock
    private ParkingSessionRepository sessionRepository;

    @Mock
    private SpaceRepository spaceRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private ParkingPenaltyRule parkingPenaltyRule;

    @InjectMocks
    private ParkingSessionService parkingSessionService;

    private Vehicle vehicle;
    private Space space;

    @BeforeEach
    void setUp() {
        vehicle = new Vehicle(1L, "CAB-1234", "CAR");
        space = mock(Space.class);
    }

    @Test
    void shouldStartParkingSessionSuccessfully() {

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        when(spaceRepository.findById(1L))
                .thenReturn(Optional.of(space));

        when(space.isOccupied()).thenReturn(false);

        when(sessionRepository.findActiveSessions())
                .thenReturn(List.of());

        when(sessionRepository.save(any(ParkingSession.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ParkingSession result =
                parkingSessionService.startSession(101L, 1L, 1L);

        assertNotNull(result);
        assertEquals(101L, result.getId());
        assertTrue(result.isActive());

        verify(spaceRepository).save(space);
        verify(sessionRepository).save(any(ParkingSession.class));
    }

    @Test
    void shouldThrowExceptionWhenVehicleNotFound() {

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                parkingSessionService.startSession(101L, 1L, 1L));
    }

    @Test
    void shouldThrowExceptionWhenSpaceIsOccupied() {

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        when(spaceRepository.findById(1L))
                .thenReturn(Optional.of(space));

        when(space.isOccupied()).thenReturn(true);

        assertThrows(ResourceConflictException.class, () ->
                parkingSessionService.startSession(101L, 1L, 1L));
    }

    @Test
    void shouldPreventVehicleFromHavingTwoActiveSessions() {

        ParkingSession existingSession =
                new ParkingSession(100L, vehicle, space, LocalDateTime.now());

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        when(spaceRepository.findById(2L))
                .thenReturn(Optional.of(space));

        when(space.isOccupied()).thenReturn(false);

        when(sessionRepository.findActiveSessions())
                .thenReturn(List.of(existingSession));

        assertThrows(ResourceConflictException.class, () ->
                parkingSessionService.startSession(101L, 1L, 2L));
    }

    @Test
    void shouldReturnAllParkingSessions() {

        ParkingSession session =
                new ParkingSession(101L, vehicle, space, LocalDateTime.now());

        when(sessionRepository.findAll())
                .thenReturn(List.of(session));

        List<ParkingSession> result =
                parkingSessionService.getAllSessions();

        assertEquals(1, result.size());
        assertEquals(101L, result.get(0).getId());
    }

    @Test
    void shouldEndParkingSessionSuccessfully() {

        ParkingSession session =
                new ParkingSession(101L, vehicle, space,
                        LocalDateTime.now().minusHours(2));

        when(sessionRepository.findById(101L))
                .thenReturn(Optional.of(session));

        when(parkingPenaltyRule.calculatePenalty(any()))
                .thenReturn(BigDecimal.ZERO);

        when(sessionRepository.save(any(ParkingSession.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ParkingSession result =
                parkingSessionService.endSession(101L);

        assertNotNull(result.getEndTime());
        assertEquals(new BigDecimal("200"),
                result.getTotalCharge());

        verify(spaceRepository).save(space);
        verify(sessionRepository).save(session);
    }
}