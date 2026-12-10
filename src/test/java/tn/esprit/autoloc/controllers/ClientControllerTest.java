package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.request.ClientRequest;
import tn.esprit.autoloc.services.IClientService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientControllerTest {

    @Mock private IClientService service;
    @InjectMocks private ClientController controller;

    @Test
    void crud() {
        Client e = new Client();
        when(service.ajouter(any(Client.class))).thenReturn(e);
        when(service.modifier(any(Client.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(ClientRequest.class)));
        assertSame(e, controller.modifier(mock(ClientRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
