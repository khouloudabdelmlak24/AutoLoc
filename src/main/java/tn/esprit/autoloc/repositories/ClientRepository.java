package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // ---------- TP JPQL ----------

    // Chaque ligne : [nom, prénom, nombre de réservations]
    @Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}