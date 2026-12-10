package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.repositories.ClientRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock private ClientRepository clientRepository;
    @InjectMocks private ClientServiceImpl service;

    @Test
    void ajouter_et_modifier() {
        Client c = new Client();
        when(clientRepository.save(c)).thenReturn(c);
        assertSame(c, service.ajouter(c));
        assertSame(c, service.modifier(c));
        verify(clientRepository, times(2)).save(c);
    }

    @Test
    void supprimer() {
        service.supprimer(1L);
        verify(clientRepository).deleteById(1L);
    }

    @Test
    void getById_trouve_et_absent() {
        Client c = new Client();
        when(clientRepository.findById(1L)).thenReturn(Optional.of(c));
        when(clientRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(c, service.getById(1L));
        assertNull(service.getById(2L));
    }

    @Test
    void getAll() {
        List<Client> l = List.of(new Client());
        when(clientRepository.findAll()).thenReturn(l);
        assertSame(l, service.getAll());
    }

    @Test
    void countReservationsByClient() {
        List<Object[]> stats = new ArrayList<>();
        when(clientRepository.countReservationsByClient()).thenReturn(stats);
        assertSame(stats, service.countReservationsByClient());
    }
}
