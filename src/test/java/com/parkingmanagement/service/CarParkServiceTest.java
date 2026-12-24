
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.CarPark;
import com.parkingmanagement.repository.CarParkRepository;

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
class CarParkServiceTest {

    @Mock
    private CarParkRepository carParkRepository;

    @InjectMocks
    private CarParkService carParkService;

    @Test
    void shouldCreateCarPark() {
        CarPark carPark = mock(CarPark.class);

        when(carParkRepository.save(carPark)).thenReturn(carPark);

        CarPark result = carParkService.createCarPark(carPark);

        assertNotNull(result);
        assertEquals(carPark, result);
        verify(carParkRepository).save(carPark);
    }

    @Test
    void shouldReturnAllCarParks() {
        List<CarPark> carParks = List.of(
                mock(CarPark.class),
                mock(CarPark.class)
        );

        when(carParkRepository.findAll()).thenReturn(carParks);

        List<CarPark> result = carParkService.getAllCarParks();

        assertEquals(2, result.size());
    }

    @Test
    void shouldReturnCarParkById() {
        CarPark carPark = mock(CarPark.class);

        when(carParkRepository.findById(1L))
                .thenReturn(Optional.of(carPark));

        CarPark result = carParkService.getCarParkById(1L);

        assertEquals(carPark, result);
    }

    @Test
    void shouldThrowExceptionWhenCarParkNotFound() {
        when(carParkRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> carParkService.getCarParkById(99L));
    }

    @Test
    void shouldDeleteCarPark() {
        CarPark carPark = mock(CarPark.class);

        when(carParkRepository.findById(1L))
                .thenReturn(Optional.of(carPark));

        carParkService.deleteCarPark(1L);

        verify(carParkRepository).deleteById(1L);
    }

    @Test
    void shouldNotDeleteCarParkWhenNotFound() {
        when(carParkRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> carParkService.deleteCarPark(99L));

        verify(carParkRepository, never()).deleteById(99L);
    }
}
