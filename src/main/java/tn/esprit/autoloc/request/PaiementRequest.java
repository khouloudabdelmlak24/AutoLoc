package tn.esprit.autoloc.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.entities.Enums.ModePaiement;

public record PaiementRequest(Long idPaiement, BigDecimal montant, LocalDate datePaiement, ModePaiement modePaiement, Long contratId) {
}
