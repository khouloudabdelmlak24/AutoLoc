package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Enums.StatutVehicule;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.repositories.EquipementRepository;
import tn.esprit.autoloc.repositories.VehiculeRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock private VehiculeRepository vehiculeRepository;
    @Mock private EquipementRepository equipementRepository;
    @InjectMocks private VehiculeServiceImpl service;

    private final BigDecimal tarif = new BigDecimal("100");

    @Test
    void ajouter_et_modifier_sauvegardent() {
        Vehicule v = new Vehicule();
        when(vehiculeRepository.save(v)).thenReturn(v);
        assertSame(v, service.ajouter(v));
        assertSame(v, service.modifier(v));
        verify(vehiculeRepository, times(2)).save(v);
    }

    @Test
    void supprimer_appelleDeleteById() {
        service.supprimer(1L);
        verify(vehiculeRepository).deleteById(1L);
    }

    @Test
    void getById_trouve_et_absent() {
        Vehicule v = new Vehicule();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(vehiculeRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(v, service.getById(1L));
        assertNull(service.getById(2L));
    }

    @Test
    void getAll_retourneLaListe() {
        List<Vehicule> l = List.of(new Vehicule());
        when(vehiculeRepository.findAll()).thenReturn(l);
        assertSame(l, service.getAll());
    }

    // ----- affecterEquipement -----

    @Test
    void affecter_vehiculeIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.empty());
        RuntimeException e = assertThrows(RuntimeException.class, () -> service.affecterEquipement(1L, 2L));
        assertTrue(e.getMessage().contains("Véhicule introuvable"));
    }

    @Test
    void affecter_equipementIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(new Vehicule()));
        when(equipementRepository.findById(2L)).thenReturn(Optional.empty());
        RuntimeException e = assertThrows(RuntimeException.class, () -> service.affecterEquipement(1L, 2L));
        assertTrue(e.getMessage().contains("Équipement introuvable"));
    }

    @Test
    void affecter_ajouteLesDeuxCotes() {
        Vehicule v = new Vehicule();
        Equipement eq = new Equipement();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(2L)).thenReturn(Optional.of(eq));
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertSame(v, service.affecterEquipement(1L, 2L));
        assertTrue(v.getEquipements().contains(eq));
        assertTrue(eq.getVehicules().contains(v));
    }

    @Test
    void affecter_dejaAffecte_neDuplique_pas() {
        Vehicule v = new Vehicule();
        Equipement eq = new Equipement();
        v.getEquipements().add(eq);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(2L)).thenReturn(Optional.of(eq));
        when(vehiculeRepository.save(v)).thenReturn(v);

        service.affecterEquipement(1L, 2L);
        assertEquals(1, v.getEquipements().size());
        assertTrue(eq.getVehicules().isEmpty());
    }

    // ----- desaffecterEquipement -----

    @Test
    void desaffecter_vehiculeIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.desaffecterEquipement(1L, 2L));
    }

    @Test
    void desaffecter_equipementIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(new Vehicule()));
        when(equipementRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.desaffecterEquipement(1L, 2L));
    }

    @Test
    void desaffecter_retireLesDeuxCotes() {
        Vehicule v = new Vehicule();
        Equipement eq = new Equipement();
        v.getEquipements().add(eq);
        eq.getVehicules().add(v);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(2L)).thenReturn(Optional.of(eq));
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertSame(v, service.desaffecterEquipement(1L, 2L));
        assertTrue(v.getEquipements().isEmpty());
        assertTrue(eq.getVehicules().isEmpty());
    }

    // ----- méthodes dérivées -----

    @Test
    void requetesDerivees_deleguentAuRepository() {
        List<Vehicule> l = List.of(new Vehicule());
        when(vehiculeRepository.findByMarque("Kia")).thenReturn(l);
        when(vehiculeRepository.findByCategorie(CategorieVehicule.SUV)).thenReturn(l);
        when(vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE)).thenReturn(l);
        when(vehiculeRepository.findByMarqueContaining("ki")).thenReturn(l);
        when(vehiculeRepository.findByModeleStartingWith("Ri")).thenReturn(l);
        when(vehiculeRepository.findByTarifJournalierGreaterThan(tarif)).thenReturn(l);
        when(vehiculeRepository.findByTarifJournalierLessThan(tarif)).thenReturn(l);
        when(vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif)).thenReturn(l);
        when(vehiculeRepository.findByMarqueAndStatut("Kia", StatutVehicule.DISPONIBLE)).thenReturn(l);
        when(vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE)).thenReturn(l);
        when(vehiculeRepository.findByMarqueAndTarifJournalierLessThan("Kia", tarif)).thenReturn(l);
        when(vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE)).thenReturn(l);
        when(vehiculeRepository.findAllByOrderByTarifJournalierDesc()).thenReturn(l);
        when(vehiculeRepository.getVehiculesByAgence(1L)).thenReturn(l);

        assertSame(l, service.getByMarque("Kia"));
        assertSame(l, service.getByCategorie(CategorieVehicule.SUV));
        assertSame(l, service.getDisponibles());
        assertSame(l, service.getByMarqueContenant("ki"));
        assertSame(l, service.getByModeleCommencantPar("Ri"));
        assertSame(l, service.getByTarifSuperieurA(tarif));
        assertSame(l, service.getByTarifInferieurA(tarif));
        assertSame(l, service.getByTarifSuperieurOuEgalA(tarif));
        assertSame(l, service.getByMarqueDisponibles("Kia"));
        assertSame(l, service.getSuvOuBerline());
        assertSame(l, service.getByMarqueEtTarifInferieurA("Kia", tarif));
        assertSame(l, service.getDisponiblesTriesParTarifCroissant());
        assertSame(l, service.getTousTriesParTarifDecroissant());
        assertSame(l, service.getVehiculesByAgence(1L));
    }

    // ----- tâches planifiées -----

    @Test
    void actualiserEtatVehicules_litLesVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(new Vehicule(), new Vehicule()));
        assertDoesNotThrow(() -> service.actualiserEtatVehicules());
        verify(vehiculeRepository).findAll();
    }

    @Test
    void genererRapportVehicules_litLesVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of());
        assertDoesNotThrow(() -> service.genererRapportVehicules());
        verify(vehiculeRepository).findAll();
    }
}
