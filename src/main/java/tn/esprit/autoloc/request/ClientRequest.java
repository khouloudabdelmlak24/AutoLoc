package tn.esprit.autoloc.request;

import java.time.LocalDate;

public record ClientRequest(Long idClient, String nom, String prenom, String email, String telephone, String numPermis, LocalDate dateInscription) {
}
