package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // Scénario 16 : maintenances dont la date de fin est comprise entre deux dates (bornes incluses)
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}