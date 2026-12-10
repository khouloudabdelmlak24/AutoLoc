package tn.esprit.autoloc.request;

import tn.esprit.autoloc.entities.Enums.Role;

public record EmployeRequest(Long idEmploye, String nom, String prenom, Role role, Long agenceId) {
}
