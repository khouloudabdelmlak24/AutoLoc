package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.request.PaiementRequest;
import tn.esprit.autoloc.services.IPaiementService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaiementControllerTest {

    @Mock private IPaiementService service;
    @InjectMocks private PaiementController controller;

    @Test
    void crud() {
        Paiement e = new Paiement();
        when(service.ajouter(any(Paiement.class))).thenReturn(e);
        when(service.modifier(any(Paiement.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(PaiementRequest.class)));
        assertSame(e, controller.modifier(mock(PaiementRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
