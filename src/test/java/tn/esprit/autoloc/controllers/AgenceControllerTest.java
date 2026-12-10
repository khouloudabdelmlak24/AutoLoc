package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.request.AgenceRequest;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceControllerTest {

    @Mock private IAgenceService service;
    @InjectMocks private AgenceController controller;

    @Test
    void crud() {
        Agence e = new Agence();
        when(service.ajouter(any(Agence.class))).thenReturn(e);
        when(service.modifier(any(Agence.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(AgenceRequest.class)));
        assertSame(e, controller.modifier(mock(AgenceRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
