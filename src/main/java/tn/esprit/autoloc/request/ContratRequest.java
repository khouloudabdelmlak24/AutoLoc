package tn.esprit.autoloc.request;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratRequest(Long idContrat, LocalDate dateSignature, BigDecimal montantTotal, boolean valide, Long reservationId) {
}
