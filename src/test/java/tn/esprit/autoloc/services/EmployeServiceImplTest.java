package tn.esprit.autoloc.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.repositories.AgenceRepository;
import tn.esprit.autoloc.repositories.EmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock private EmployeRepository employeRepository;
    @Mock private AgenceRepository agenceRepository;
    @InjectMocks private EmployeServiceImpl service;

    @Test
    void ajouter_et_modifier() {
        Employe e = new Employe();
        when(employeRepository.save(e)).thenReturn(e);
        assertSame(e, service.ajouter(e));
        assertSame(e, service.modifier(e));
        verify(employeRepository, times(2)).save(e);
    }

    @Test
    void supprimer() {
        service.supprimer(1L);
        verify(employeRepository).deleteById(1L);
    }

    @Test
    void getById_trouve_et_absent() {
        Employe e = new Employe();
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(employeRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(e, service.getById(1L));
        assertNull(service.getById(2L));
    }

    @Test
    void getAll() {
        List<Employe> l = List.of(new Employe());
        when(employeRepository.findAll()).thenReturn(l);
        assertSame(l, service.getAll());
    }

    // ----- desaffecterEmploye -----

    @Test
    void desaffecter_introuvable() {
        when(employeRepository.findById(1L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.desaffecterEmploye(1L));
        assertTrue(ex.getMessage().contains("Employé introuvable"));
    }

    @Test
    void desaffecter_avecAgence_retireDesDeuxCotes() {
        Employe e = new Employe();
        Agence a = new Agence();
        e.setAgence(a);
        a.getEmployes().add(e);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(employeRepository.save(e)).thenReturn(e);

        assertSame(e, service.desaffecterEmploye(1L));
        assertNull(e.getAgence());
        assertTrue(a.getEmployes().isEmpty());
    }

    @Test
    void desaffecter_sansAgence() {
        Employe e = new Employe();
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(employeRepository.save(e)).thenReturn(e);
        assertNull(service.desaffecterEmploye(1L).getAgence());
    }

    // ----- affecterEmploye -----

    @Test
    void affecter_employeIntrouvable() {
        when(employeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.affecterEmploye(1L, 2L));
    }

    @Test
    void affecter_agenceIntrouvable() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(new Employe()));
        when(agenceRepository.findById(2L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.affecterEmploye(1L, 2L));
        assertTrue(ex.getMessage().contains("Agence introuvable"));
    }

    @Test
    void affecter_sansAncienneAgence() {
        Employe e = new Employe();
        Agence nouvelle = new Agence();
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(nouvelle));
        when(employeRepository.save(e)).thenReturn(e);

        assertSame(e, service.affecterEmploye(1L, 2L));
        assertSame(nouvelle, e.getAgence());
        assertTrue(nouvelle.getEmployes().contains(e));
    }

    @Test
    void affecter_avecAncienneAgence_transfere() {
        Employe e = new Employe();
        Agence ancienne = new Agence();
        Agence nouvelle = new Agence();
        e.setAgence(ancienne);
        ancienne.getEmployes().add(e);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(nouvelle));
        when(employeRepository.save(e)).thenReturn(e);

        service.affecterEmploye(1L, 2L);
        assertTrue(ancienne.getEmployes().isEmpty());
        assertSame(nouvelle, e.getAgence());
        assertTrue(nouvelle.getEmployes().contains(e));
    }
}
