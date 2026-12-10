package tn.esprit.autoloc.request;

import java.time.LocalDate;

public record MaintenanceRequest(Long idMaintenance, LocalDate dateDebut, LocalDate dateFin, String description, Long vehiculeId) {
}
