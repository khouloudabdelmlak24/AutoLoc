package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.repositories.MaintenanceRepository;
import tn.esprit.autoloc.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicesRequetesTest {

    @Mock private MaintenanceRepository maintenanceRepository;
    @Mock private ReservationRepository reservationRepository;
    @InjectMocks private MaintenanceServiceImpl maintenanceService;
    @InjectMocks private ReservationServiceImpl reservationService;

    private final LocalDate d1 = LocalDate.of(2026, 1, 1);
    private final LocalDate d2 = LocalDate.of(2026, 2, 1);

    @Test
    void maintenance_dateFinEntre() {
        List<Maintenance> l = List.of(new Maintenance());
        when(maintenanceRepository.findByDateFinBetween(d1, d2)).thenReturn(l);
        assertSame(l, maintenanceService.getByDateFinEntre(d1, d2));
    }

    @Test
    void reservation_requetes() {
        List<Reservation> l = List.of(new Reservation());
        when(reservationRepository.findByDateDebutAfter(d1)).thenReturn(l);
        when(reservationRepository.findByDateFinBefore(d2)).thenReturn(l);
        when(reservationRepository.getReservationsByClient(5L)).thenReturn(l);
        assertSame(l, reservationService.getByDateDebutApres(d1));
        assertSame(l, reservationService.getByDateFinAvant(d2));
        assertSame(l, reservationService.getReservationsByClient(5L));
    }
}
