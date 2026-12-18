package com.example.client;

import com.example.client.entities.Client;
import com.example.client.repositories.ClientRepository;
import com.example.client.services.ClientService;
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
class ClientServiceTest {
    @Mock ClientRepository repository;
    @InjectMocks ClientService service;

    @Test
    void listsClients() {
        Client client = new Client(1L, "Ali", 25f);
        when(repository.findAll()).thenReturn(List.of(client));
        assertEquals(List.of(client), service.findAll());
    }

    @Test
    void findsExistingClient() throws Exception {
        Client client = new Client(1L, "Ali", 25f);
        when(repository.findById(1L)).thenReturn(Optional.of(client));
        assertSame(client, service.findById(1L));
    }

    @Test
    void rejectsUnknownClient() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(Exception.class, () -> service.findById(2L));
    }

    @Test
    void savesClient() {
        Client client = new Client(null, "Ali", 25f);
        service.addClient(client);
        verify(repository).save(client);
    }
}
