package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.repositories.MaintenanceRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock private MaintenanceRepository repository;
    @InjectMocks private MaintenanceServiceImpl service;

    @Test
    void crud() {
        Maintenance e = new Maintenance();
        when(repository.save(e)).thenReturn(e);
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.findById(2L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(e));

        assertSame(e, service.ajouter(e));
        assertSame(e, service.modifier(e));
        assertSame(e, service.getById(1L));
        assertNull(service.getById(2L));
        assertEquals(1, service.getAll().size());
        service.supprimer(3L);
        verify(repository).deleteById(3L);
    }
}
