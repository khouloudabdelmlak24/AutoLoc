package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.request.MaintenanceRequest;
import tn.esprit.autoloc.services.IMaintenanceService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceControllerTest {

    @Mock private IMaintenanceService service;
    @InjectMocks private MaintenanceController controller;

    @Test
    void crud() {
        Maintenance e = new Maintenance();
        when(service.ajouter(any(Maintenance.class))).thenReturn(e);
        when(service.modifier(any(Maintenance.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(MaintenanceRequest.class)));
        assertSame(e, controller.modifier(mock(MaintenanceRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
