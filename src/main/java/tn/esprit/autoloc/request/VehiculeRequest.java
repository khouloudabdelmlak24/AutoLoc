package tn.esprit.autoloc.request;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Enums.StatutVehicule;

public record VehiculeRequest(Long idVehicule, String immatriculation, String marque, String modele, CategorieVehicule categorie, BigDecimal tarifJournalier, StatutVehicule statut, Long agenceId, List<Long> equipementIds) {
}
