package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.request.ReservationRequest;
import tn.esprit.autoloc.services.IReservationService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    @Mock private IReservationService service;
    @InjectMocks private ReservationController controller;

    @Test
    void crud() {
        Reservation e = new Reservation();
        when(service.ajouter(any(Reservation.class))).thenReturn(e);
        when(service.modifier(any(Reservation.class))).thenReturn(e);
        when(service.getById(1L)).thenReturn(e);
        when(service.getAll()).thenReturn(List.of(e));

        assertSame(e, controller.ajouter(mock(ReservationRequest.class)));
        assertSame(e, controller.modifier(mock(ReservationRequest.class)));
        assertSame(e, controller.getById(1L));
        assertEquals(1, controller.getAll().size());
        controller.supprimer(4L);
        verify(service).supprimer(4L);
    }
}
