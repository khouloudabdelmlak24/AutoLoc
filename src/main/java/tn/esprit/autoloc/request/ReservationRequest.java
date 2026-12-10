package tn.esprit.autoloc.request;

import java.time.LocalDate;
import tn.esprit.autoloc.entities.Enums.StatutReservation;

public record ReservationRequest(Long idReservation, LocalDate dateDebut, LocalDate dateFin, StatutReservation statut, Long clientId, Long vehiculeId) {
}
