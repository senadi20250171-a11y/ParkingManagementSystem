
package com.parkingmanagement.controller;

import tools.jackson.databind.ObjectMapper;
import com.parkingmanagement.model.CarPark;
import com.parkingmanagement.service.CarParkService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarParkController.class)
class CarParkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CarParkService carParkService;

    @Test
    void shouldCreateCarPark() throws Exception {

        CarPark carPark =
                new CarPark(1L, "Main Car Park", "Colombo", 100);

        when(carParkService.createCarPark(any(CarPark.class)))
                .thenReturn(carPark);

        mockMvc.perform(post("/car-parks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(carPark)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Main Car Park"))
                .andExpect(jsonPath("$.location").value("Colombo"))
                .andExpect(jsonPath("$.totalSpaces").value(100));
    }

    @Test
    void shouldGetAllCarParks() throws Exception {

        List<CarPark> carParks = List.of(
                new CarPark(1L, "Main Car Park", "Colombo", 100),
                new CarPark(2L, "City Car Park", "Kandy", 80)
        );

        when(carParkService.getAllCarParks())
                .thenReturn(carParks);

        mockMvc.perform(get("/car-parks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Main Car Park"));
    }

    @Test
    void shouldGetCarParkById() throws Exception {

        CarPark carPark =
                new CarPark(1L, "Main Car Park", "Colombo", 100);

        when(carParkService.getCarParkById(1L))
                .thenReturn(carPark);

        mockMvc.perform(get("/car-parks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Main Car Park"));
    }

    @Test
    void shouldDeleteCarPark() throws Exception {

        doNothing().when(carParkService).deleteCarPark(1L);

        mockMvc.perform(delete("/car-parks/1"))
                .andExpect(status().isNoContent());

        verify(carParkService).deleteCarPark(1L);
    }
}
