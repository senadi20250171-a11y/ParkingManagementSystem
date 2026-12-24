
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.Vehicle;
import com.parkingmanagement.repository.VehicleRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    @Test
    void shouldRegisterVehicle() {
        Vehicle vehicle = mock(Vehicle.class);

        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);

        Vehicle result = vehicleService.registerVehicle(vehicle);

        assertNotNull(result);
        assertEquals(vehicle, result);
        verify(vehicleRepository).save(vehicle);
    }

    @Test
    void shouldReturnAllVehicles() {
        List<Vehicle> vehicles = List.of(
                mock(Vehicle.class),
                mock(Vehicle.class)
        );

        when(vehicleRepository.findAll()).thenReturn(vehicles);

        List<Vehicle> result = vehicleService.getAllVehicles();

        assertEquals(2, result.size());
    }

    @Test
    void shouldReturnVehicleById() {
        Vehicle vehicle = mock(Vehicle.class);

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        Vehicle result = vehicleService.getVehicleById(1L);

        assertEquals(vehicle, result);
    }

    @Test
    void shouldThrowExceptionWhenVehicleNotFound() {
        when(vehicleRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.getVehicleById(99L));
    }

    @Test
    void shouldFindVehicleByRegistrationNumber() {
        Vehicle vehicle = mock(Vehicle.class);

        when(vehicleRepository.findByRegistrationNumber("CAB-1234"))
                .thenReturn(Optional.of(vehicle));

        Vehicle result =
                vehicleService.getVehicleByRegistrationNumber("CAB-1234");

        assertEquals(vehicle, result);
    }

    @Test
    void shouldThrowExceptionWhenRegistrationNumberNotFound() {
        when(vehicleRepository.findByRegistrationNumber("XXX-9999"))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.getVehicleByRegistrationNumber("XXX-9999"));
    }

    @Test
    void shouldDeleteVehicle() {
        Vehicle vehicle = mock(Vehicle.class);

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        vehicleService.deleteVehicle(1L);

        verify(vehicleRepository).deleteById(1L);
    }

    @Test
    void shouldNotDeleteVehicleWhenNotFound() {
        when(vehicleRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.deleteVehicle(99L));

        verify(vehicleRepository, never()).deleteById(99L);
    }
}
