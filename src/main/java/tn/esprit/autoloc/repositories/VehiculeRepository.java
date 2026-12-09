package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Enums.StatutVehicule;
import tn.esprit.autoloc.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ---------- TP Keyword ----------

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : véhicules ayant un statut donné (le service passera DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5 : marque contenant une chaîne saisie
    List<Vehicule> findByMarqueContaining(String texte);

    // Scénario 6 : modèle commençant par une chaîne saisie
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // Scénario 8 : tarif strictement supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : tarif strictement inférieur à une valeur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : tarif supérieur ou égal à une valeur
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Scénario 11 : marque donnée ET statut donné (le service passera DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : catégorie SUV OU BERLINE (le service passe les deux valeurs)
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13 : marque donnée ET tarif inférieur à une valeur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Scénario 17 : véhicules d'un statut donné, tarif croissant (le service passera DISPONIBLE)
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : tous les véhicules, tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ---------- TP JPQL ----------

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}