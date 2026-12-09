package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ---------- TP Keyword ----------

    // Scénario 14 : réservations dont la date de début est postérieure à une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15 : réservations dont la date de fin est antérieure à une date
    List<Reservation> findByDateFinBefore(LocalDate date);

    // ---------- TP JPQL ----------

    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}