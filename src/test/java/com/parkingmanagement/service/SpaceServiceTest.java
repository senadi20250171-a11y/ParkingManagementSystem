
package com.parkingmanagement.service;

import com.parkingmanagement.exception.ResourceNotFoundException;
import com.parkingmanagement.model.Space;
import com.parkingmanagement.repository.SpaceRepository;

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
class SpaceServiceTest {

    @Mock
    private SpaceRepository spaceRepository;

    @InjectMocks
    private SpaceService spaceService;

    @Test
    void shouldCreateSpace() {
        Space space = mock(Space.class);

        when(spaceRepository.save(space)).thenReturn(space);

        Space result = spaceService.createSpace(space);

        assertNotNull(result);
        assertEquals(space, result);
        verify(spaceRepository).save(space);
    }

    @Test
    void shouldReturnAllSpaces() {
        List<Space> spaces = List.of(
                mock(Space.class),
                mock(Space.class)
        );

        when(spaceRepository.findAll()).thenReturn(spaces);

        List<Space> result = spaceService.getAllSpaces();

        assertEquals(2, result.size());
    }

    @Test
    void shouldReturnSpaceById() {
        Space space = mock(Space.class);

        when(spaceRepository.findById(1L))
                .thenReturn(Optional.of(space));

        Space result = spaceService.getSpaceById(1L);

        assertEquals(space, result);
    }

    @Test
    void shouldThrowExceptionWhenSpaceNotFound() {
        when(spaceRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> spaceService.getSpaceById(99L));
    }

    @Test
    void shouldDeleteSpace() {
        Space space = mock(Space.class);

        when(spaceRepository.findById(1L))
                .thenReturn(Optional.of(space));

        spaceService.deleteSpace(1L);

        verify(spaceRepository).deleteById(1L);
    }

    @Test
    void shouldNotDeleteSpaceWhenNotFound() {
        when(spaceRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> spaceService.deleteSpace(99L));

        verify(spaceRepository, never()).deleteById(99L);
    }
}
