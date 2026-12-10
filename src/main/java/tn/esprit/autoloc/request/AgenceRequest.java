package tn.esprit.autoloc.request;

import java.util.List;

public record AgenceRequest(Long idAgence, String nom, String ville, String adresse, String telephone, List<VehiculeRequest> vehicules) {
}
