package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.repositories.AgenceRepository;
import tn.esprit.autoloc.repositories.VehiculeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock private AgenceRepository agenceRepository;
    @Mock private VehiculeRepository vehiculeRepository;
    @InjectMocks private AgenceServiceImpl service;

    @Test
    void ajouter_et_modifier() {
        Agence a = new Agence();
        when(agenceRepository.save(a)).thenReturn(a);
        assertSame(a, service.ajouter(a));
        assertSame(a, service.modifier(a));
        verify(agenceRepository, times(2)).save(a);
    }

    @Test
    void supprimer() {
        service.supprimer(1L);
        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void getById_trouve_et_absent() {
        Agence a = new Agence();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        when(agenceRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(a, service.getById(1L));
        assertNull(service.getById(2L));
    }

    @Test
    void getAll() {
        List<Agence> l = List.of(new Agence());
        when(agenceRepository.findAll()).thenReturn(l);
        assertSame(l, service.getAll());
    }

    @Test
    void ajouterAgenceEtAffecterVehicules_enregistreChaqueVehicule() {
        Agence a = new Agence();
        Vehicule v1 = new Vehicule();
        Vehicule v2 = new Vehicule();
        a.setVehicules(new ArrayList<>(List.of(v1, v2)));
        when(agenceRepository.save(a)).thenReturn(a);

        Agence res = service.ajouterAgenceEtAffecterVehicules(a);

        assertSame(a, res);
        assertSame(a, v1.getAgence());
        assertSame(a, v2.getAgence());
        verify(vehiculeRepository).save(v1);
        verify(vehiculeRepository).save(v2);
    }

    @Test
    void ajouterAgenceEtAffecterVehicules_sansVehicule() {
        Agence a = new Agence();
        when(agenceRepository.save(a)).thenReturn(a);
        assertSame(a, service.ajouterAgenceEtAffecterVehicules(a));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void requetesDerivees_et_jpql() {
        List<Agence> l = List.of(new Agence());
        List<Object[]> stats = new ArrayList<>();
        when(agenceRepository.findByVille("Tunis")).thenReturn(l);
        when(agenceRepository.findByNomEndingWith("Centre")).thenReturn(l);
        when(agenceRepository.countVehiculesByAgence()).thenReturn(stats);

        assertSame(l, service.getByVille("Tunis"));
        assertSame(l, service.getByNomSeTerminantPar("Centre"));
        assertSame(stats, service.countVehiculesByAgence());
    }

    @Test
    void suivreNombreAgences_litLesAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(new Agence()));
        assertDoesNotThrow(() -> service.suivreNombreAgences());
        verify(agenceRepository).findAll();
    }
}
