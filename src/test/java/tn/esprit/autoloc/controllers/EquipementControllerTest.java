package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.request.EquipementRequest;
import tn.esprit.autoloc.services.IEquipementService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipementControllerTest {

    @Mock private IEquipementService service;
    @InjectMocks private EquipementController controller;

    @Test
    void crud() {
        Equipement e = new Equipement();
        when(service.ajouter(any(Equipement.class))).thenReturn(e);
        when(service.modifier(any(Equipement.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(EquipementRequest.class)));
        assertSame(e, controller.modifier(mock(EquipementRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
