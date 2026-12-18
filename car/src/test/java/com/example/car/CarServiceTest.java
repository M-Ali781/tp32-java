package com.example.car;

import com.example.car.entities.Car;
import com.example.car.entities.Client;
import com.example.car.repositories.CarRepository;
import com.example.car.services.CarService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {
    @Mock CarRepository repository;
    @Mock RestTemplate restTemplate;
    @InjectMocks CarService service;

    @Test
    void mapsCarToMatchingClient() {
        Car car = new Car(1L, "Renault", "Clio", "ABC", 7L);
        Client client = new Client(7L, "Ali", 25);
        when(repository.findAll()).thenReturn(List.of(car));
        when(restTemplate.getForEntity(anyString(), eq(Client[].class)))
            .thenReturn(ResponseEntity.ok(new Client[]{client}));
        var result = service.findAll();
        assertEquals(1, result.size());
        assertEquals("Clio", result.get(0).getModel());
        assertEquals(client, result.get(0).getClient());
    }

    @Test
    void rejectsUnknownCar() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(Exception.class, () -> service.findById(9L));
        verifyNoInteractions(restTemplate);
    }
}
