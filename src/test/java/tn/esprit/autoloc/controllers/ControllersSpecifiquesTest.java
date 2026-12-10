package tn.esprit.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.request.AgenceRequest;
import tn.esprit.autoloc.services.IAgenceService;
import tn.esprit.autoloc.services.IClientService;
import tn.esprit.autoloc.services.IEmployeService;
import tn.esprit.autoloc.services.IMaintenanceService;
import tn.esprit.autoloc.services.IReservationService;
import tn.esprit.autoloc.services.IVehiculeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ControllersSpecifiquesTest {

    @Mock private IAgenceService agenceService;
    @Mock private IClientService clientService;
    @Mock private IEmployeService employeService;
    @Mock private IMaintenanceService maintenanceService;
    @Mock private IReservationService reservationService;
    @Mock private IVehiculeService vehiculeService;

    @InjectMocks private AgenceController agenceController;
    @InjectMocks private ClientController clientController;
    @InjectMocks private EmployeController employeController;
    @InjectMocks private MaintenanceController maintenanceController;
    @InjectMocks private ReservationController reservationController;
    @InjectMocks private VehiculeController vehiculeController;

    private final LocalDate d1 = LocalDate.of(2026, 1, 1);
    private final LocalDate d2 = LocalDate.of(2026, 2, 1);

    @Test
    void agence() {
        Agence a = new Agence();
        List<Agence> l = List.of(a);
        List<Object[]> stats = new ArrayList<>();
        when(agenceService.ajouterAgenceEtAffecterVehicules(any(Agence.class))).thenReturn(a);
        when(agenceService.getByVille("Tunis")).thenReturn(l);
        when(agenceService.getByNomSeTerminantPar("Centre")).thenReturn(l);
        when(agenceService.countVehiculesByAgence()).thenReturn(stats);

        assertSame(a, agenceController.ajouterAgenceEtAffecterVehicules(mock(AgenceRequest.class)));
        assertSame(l, agenceController.getByVille("Tunis"));
        assertSame(l, agenceController.getByNomSeTerminantPar("Centre"));
        assertSame(stats, agenceController.countVehiculesByAgence());
    }

    @Test
    void client() {
        List<Object[]> stats = new ArrayList<>();
        when(clientService.countReservationsByClient()).thenReturn(stats);
        assertSame(stats, clientController.countReservationsByClient());
    }

    @Test
    void employe() {
        Employe e = new Employe();
        when(employeService.affecterEmploye(1L, 2L)).thenReturn(e);
        when(employeService.desaffecterEmploye(1L)).thenReturn(e);
        assertSame(e, employeController.affecterEmploye(1L, 2L));
        assertSame(e, employeController.desaffecterEmploye(1L));
    }

    @Test
    void maintenance() {
        List<Maintenance> l = List.of(new Maintenance());
        when(maintenanceService.getByDateFinEntre(d1, d2)).thenReturn(l);
        assertSame(l, maintenanceController.getByDateFinEntre(d1, d2));
    }

    @Test
    void reservation() {
        List<Reservation> l = List.of(new Reservation());
        when(reservationService.getByDateDebutApres(d1)).thenReturn(l);
        when(reservationService.getByDateFinAvant(d2)).thenReturn(l);
        when(reservationService.getReservationsByClient(7L)).thenReturn(l);
        assertSame(l, reservationController.getByDateDebutApres(d1));
        assertSame(l, reservationController.getByDateFinAvant(d2));
        assertSame(l, reservationController.getReservationsByClient(7L));
    }

    @Test
    void vehicule_affectations() {
        Vehicule v = new Vehicule();
        when(vehiculeService.affecterEquipement(1L, 2L)).thenReturn(v);
        when(vehiculeService.desaffecterEquipement(1L, 2L)).thenReturn(v);
        assertSame(v, vehiculeController.affecterEquipement(1L, 2L));
        assertSame(v, vehiculeController.desaffecterEquipement(1L, 2L));
    }

    @Test
    void vehicule_recherches() {
        List<Vehicule> l = List.of(new Vehicule());
        BigDecimal t = new BigDecimal("100");
        when(vehiculeService.getByMarque("Kia")).thenReturn(l);
        when(vehiculeService.getByCategorie(CategorieVehicule.SUV)).thenReturn(l);
        when(vehiculeService.getDisponibles()).thenReturn(l);
        when(vehiculeService.getByMarqueContenant("ki")).thenReturn(l);
        when(vehiculeService.getByModeleCommencantPar("Ri")).thenReturn(l);
        when(vehiculeService.getByTarifSuperieurA(t)).thenReturn(l);
        when(vehiculeService.getByTarifInferieurA(t)).thenReturn(l);
        when(vehiculeService.getByTarifSuperieurOuEgalA(t)).thenReturn(l);
        when(vehiculeService.getByMarqueDisponibles("Kia")).thenReturn(l);
        when(vehiculeService.getSuvOuBerline()).thenReturn(l);
        when(vehiculeService.getByMarqueEtTarifInferieurA("Kia", t)).thenReturn(l);
        when(vehiculeService.getDisponiblesTriesParTarifCroissant()).thenReturn(l);
        when(vehiculeService.getTousTriesParTarifDecroissant()).thenReturn(l);
        when(vehiculeService.getVehiculesByAgence(1L)).thenReturn(l);

        assertSame(l, vehiculeController.getByMarque("Kia"));
        assertSame(l, vehiculeController.getByCategorie(CategorieVehicule.SUV));
        assertSame(l, vehiculeController.getDisponibles());
        assertSame(l, vehiculeController.getByMarqueContenant("ki"));
        assertSame(l, vehiculeController.getByModeleCommencantPar("Ri"));
        assertSame(l, vehiculeController.getByTarifSuperieurA(t));
        assertSame(l, vehiculeController.getByTarifInferieurA(t));
        assertSame(l, vehiculeController.getByTarifSuperieurOuEgalA(t));
        assertSame(l, vehiculeController.getByMarqueDisponibles("Kia"));
        assertSame(l, vehiculeController.getSuvOuBerline());
        assertSame(l, vehiculeController.getByMarqueEtTarifInferieurA("Kia", t));
        assertSame(l, vehiculeController.getDisponiblesTriesParTarifCroissant());
        assertSame(l, vehiculeController.getTousTriesParTarifDecroissant());
        assertSame(l, vehiculeController.getVehiculesByAgence(1L));
    }
}
