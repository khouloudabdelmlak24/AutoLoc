package tn.esprit.autoloc.request;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Enums.ModePaiement;
import tn.esprit.autoloc.entities.Enums.Role;
import tn.esprit.autoloc.entities.Enums.StatutReservation;
import tn.esprit.autoloc.entities.Enums.StatutVehicule;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.entities.Vehicule;

import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DtoMapperTest {

    private static final LocalDate D1 = LocalDate.of(2026, 1, 10);
    private static final LocalDate D2 = LocalDate.of(2026, 1, 20);

    @Test
    void constructeurPrive() throws Exception {
        Constructor<DtoMapper> c = DtoMapper.class.getDeclaredConstructor();
        c.setAccessible(true);
        assertNotNull(c.newInstance());
    }

    @Test
    void toAgence_avecIdEtVehicules() {
        VehiculeRequest vr = new VehiculeRequest(5L, "123 TUN 4567", "Kia", "Rio",
                CategorieVehicule.SUV, new BigDecimal("80.00"), StatutVehicule.DISPONIBLE, null, null);
        AgenceRequest r = new AgenceRequest(1L, "Nom", "Tunis", "Adr", "71000000", List.of(vr));
        Agence a = DtoMapper.toAgence(r, true);
        assertEquals(1L, a.getIdAgence());
        assertEquals("Nom", a.getNom());
        assertEquals("Tunis", a.getVille());
        assertEquals("Adr", a.getAdresse());
        assertEquals("71000000", a.getTelephone());
        assertEquals(1, a.getVehicules().size());
        assertEquals(5L, a.getVehicules().get(0).getIdVehicule());
    }

    @Test
    void toAgence_sansIdSansVehicules() {
        AgenceRequest r = new AgenceRequest(1L, "Nom", "Tunis", "Adr", "71", null);
        Agence a = DtoMapper.toAgence(r, false);
        assertNull(a.getIdAgence());
        assertTrue(a.getVehicules().isEmpty());
    }

    @Test
    void toClient_avecEtSansId() {
        ClientRequest r = new ClientRequest(2L, "Ben", "Ali", "a@b.tn", "20", "P1", D1);
        Client c = DtoMapper.toClient(r, true);
        assertEquals(2L, c.getIdClient());
        assertEquals("Ben", c.getNom());
        assertEquals("Ali", c.getPrenom());
        assertEquals("a@b.tn", c.getEmail());
        assertEquals("20", c.getTelephone());
        assertEquals("P1", c.getNumPermis());
        assertEquals(D1, c.getDateInscription());
        assertNull(DtoMapper.toClient(r, false).getIdClient());
    }

    @Test
    void toContrat_avecReservation() {
        ContratRequest r = new ContratRequest(3L, D1, new BigDecimal("500.00"), true, 9L);
        Contrat c = DtoMapper.toContrat(r, true);
        assertEquals(3L, c.getIdContrat());
        assertEquals(D1, c.getDateSignature());
        assertEquals(new BigDecimal("500.00"), c.getMontantTotal());
        assertTrue(c.isValide());
        assertEquals(9L, c.getReservation().getIdReservation());
    }

    @Test
    void toContrat_sansIdSansReservation() {
        ContratRequest r = new ContratRequest(3L, D1, BigDecimal.TEN, false, null);
        Contrat c = DtoMapper.toContrat(r, false);
        assertNull(c.getIdContrat());
        assertNull(c.getReservation());
    }

    @Test
    void toEmploye_avecAgence() {
        EmployeRequest r = new EmployeRequest(4L, "N", "P", Role.values()[0], 7L);
        Employe e = DtoMapper.toEmploye(r, true);
        assertEquals(4L, e.getIdEmploye());
        assertEquals("N", e.getNom());
        assertEquals("P", e.getPrenom());
        assertEquals(Role.values()[0], e.getRole());
        assertEquals(7L, e.getAgence().getIdAgence());
    }

    @Test
    void toEmploye_sansIdSansAgence() {
        Employe e = DtoMapper.toEmploye(new EmployeRequest(4L, "N", "P", null, null), false);
        assertNull(e.getIdEmploye());
        assertNull(e.getAgence());
    }

    @Test
    void toEquipement_avecEtSansId() {
        EquipementRequest r = new EquipementRequest(6L, "GPS");
        Equipement e = DtoMapper.toEquipement(r, true);
        assertEquals(6L, e.getIdEquipement());
        assertEquals("GPS", e.getLibelle());
        assertNull(DtoMapper.toEquipement(r, false).getIdEquipement());
    }

    @Test
    void toMaintenance_avecVehicule() {
        MaintenanceRequest r = new MaintenanceRequest(8L, D1, D2, "Vidange", 5L);
        Maintenance m = DtoMapper.toMaintenance(r, true);
        assertEquals(8L, m.getIdMaintenance());
        assertEquals(D1, m.getDateDebut());
        assertEquals(D2, m.getDateFin());
        assertEquals("Vidange", m.getDescription());
        assertEquals(5L, m.getVehicule().getIdVehicule());
    }

    @Test
    void toMaintenance_sansIdSansVehicule() {
        Maintenance m = DtoMapper.toMaintenance(new MaintenanceRequest(8L, D1, D2, "x", null), false);
        assertNull(m.getIdMaintenance());
        assertNull(m.getVehicule());
    }

    @Test
    void toPaiement_avecContrat() {
        PaiementRequest r = new PaiementRequest(10L, new BigDecimal("99.90"), D1, ModePaiement.values()[0], 3L);
        Paiement p = DtoMapper.toPaiement(r, true);
        assertEquals(10L, p.getIdPaiement());
        assertEquals(new BigDecimal("99.90"), p.getMontant());
        assertEquals(D1, p.getDatePaiement());
        assertEquals(ModePaiement.values()[0], p.getModePaiement());
        assertEquals(3L, p.getContrat().getIdContrat());
    }

    @Test
    void toPaiement_sansIdSansContrat() {
        Paiement p = DtoMapper.toPaiement(new PaiementRequest(10L, BigDecimal.ONE, D1, null, null), false);
        assertNull(p.getIdPaiement());
        assertNull(p.getContrat());
    }

    @Test
    void toReservation_avecClientEtVehicule() {
        ReservationRequest r = new ReservationRequest(11L, D1, D2, StatutReservation.values()[0], 2L, 5L);
        Reservation res = DtoMapper.toReservation(r, true);
        assertEquals(11L, res.getIdReservation());
        assertEquals(D1, res.getDateDebut());
        assertEquals(D2, res.getDateFin());
        assertEquals(StatutReservation.values()[0], res.getStatut());
        assertEquals(2L, res.getClient().getIdClient());
        assertEquals(5L, res.getVehicule().getIdVehicule());
    }

    @Test
    void toReservation_sansIdSansReferences() {
        Reservation res = DtoMapper.toReservation(new ReservationRequest(11L, D1, D2, null, null, null), false);
        assertNull(res.getIdReservation());
        assertNull(res.getClient());
        assertNull(res.getVehicule());
    }

    @Test
    void toVehicule_avecAgenceEtEquipements() {
        VehiculeRequest r = new VehiculeRequest(5L, "123 TUN 4567", "Kia", "Rio", CategorieVehicule.SUV,
                new BigDecimal("80.00"), StatutVehicule.DISPONIBLE, 1L, List.of(1L, 2L));
        Vehicule v = DtoMapper.toVehicule(r, true);
        assertEquals(5L, v.getIdVehicule());
        assertEquals("123 TUN 4567", v.getImmatriculation());
        assertEquals("Kia", v.getMarque());
        assertEquals("Rio", v.getModele());
        assertEquals(CategorieVehicule.SUV, v.getCategorie());
        assertEquals(new BigDecimal("80.00"), v.getTarifJournalier());
        assertEquals(StatutVehicule.DISPONIBLE, v.getStatut());
        assertEquals(1L, v.getAgence().getIdAgence());
        assertEquals(2, v.getEquipements().size());
        assertEquals(2L, v.getEquipements().get(1).getIdEquipement());
    }

    @Test
    void toVehicule_sansIdSansAgenceSansEquipements() {
        VehiculeRequest r = new VehiculeRequest(5L, "X", "Kia", "Rio", null, null, null, null, null);
        Vehicule v = DtoMapper.toVehicule(r, false);
        assertNull(v.getIdVehicule());
        assertNull(v.getAgence());
        assertTrue(v.getEquipements().isEmpty());
    }
}
