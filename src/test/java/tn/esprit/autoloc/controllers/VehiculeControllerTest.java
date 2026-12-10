package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.request.VehiculeRequest;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeControllerTest {

    @Mock private IVehiculeService service;
    @InjectMocks private VehiculeController controller;

    @Test
    void crud() {
        Vehicule e = new Vehicule();
        when(service.ajouter(any(Vehicule.class))).thenReturn(e);
        when(service.modifier(any(Vehicule.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(VehiculeRequest.class)));
        assertSame(e, controller.modifier(mock(VehiculeRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
