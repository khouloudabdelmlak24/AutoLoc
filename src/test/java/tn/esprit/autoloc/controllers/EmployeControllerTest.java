package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.request.EmployeRequest;
import tn.esprit.autoloc.services.IEmployeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeControllerTest {

    @Mock private IEmployeService service;
    @InjectMocks private EmployeController controller;

    @Test
    void crud() {
        Employe e = new Employe();
        when(service.ajouter(any(Employe.class))).thenReturn(e);
        when(service.modifier(any(Employe.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(EmployeRequest.class)));
        assertSame(e, controller.modifier(mock(EmployeRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
