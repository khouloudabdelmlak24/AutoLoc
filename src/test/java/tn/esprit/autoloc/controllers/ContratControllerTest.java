package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.request.ContratRequest;
import tn.esprit.autoloc.services.IContratService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContratControllerTest {

    @Mock private IContratService service;
    @InjectMocks private ContratController controller;

    @Test
    void crud() {
        Contrat e = new Contrat();
        when(service.ajouter(any(Contrat.class))).thenReturn(e);
        when(service.modifier(any(Contrat.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(ContratRequest.class)));
        assertSame(e, controller.modifier(mock(ContratRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
