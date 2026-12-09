package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

        // ---------- TP Keyword ----------

        // Scénario 4 : agences situées dans une ville donnée
        List<Agence> findByVille(String ville);

        // Scénario 7 : nom se terminant par une chaîne saisie
        List<Agence> findByNomEndingWith(String suffixe);

        // ---------- TP JPQL ----------

        // Chaque ligne : [nom de l'agence, nombre de véhicules]
        @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
        List<Object[]> countVehiculesByAgence();
}