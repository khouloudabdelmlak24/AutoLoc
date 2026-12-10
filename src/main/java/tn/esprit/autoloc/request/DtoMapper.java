package tn.esprit.autoloc.request;

import java.util.ArrayList;
import java.util.List;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.entities.Vehicule;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static Agence toAgence(AgenceRequest r, boolean avecId) {
        Agence a = new Agence();
        if (avecId) {
            a.setIdAgence(r.idAgence());
        }
        a.setNom(r.nom());
        a.setVille(r.ville());
        a.setAdresse(r.adresse());
        a.setTelephone(r.telephone());
        if (r.vehicules() != null) {
            List<Vehicule> liste = new ArrayList<>();
            for (VehiculeRequest v : r.vehicules()) {
                liste.add(toVehicule(v, true));
            }
            a.setVehicules(liste);
        }
        return a;
    }

    public static Client toClient(ClientRequest r, boolean avecId) {
        Client c = new Client();
        if (avecId) {
            c.setIdClient(r.idClient());
        }
        c.setNom(r.nom());
        c.setPrenom(r.prenom());
        c.setEmail(r.email());
        c.setTelephone(r.telephone());
        c.setNumPermis(r.numPermis());
        c.setDateInscription(r.dateInscription());
        return c;
    }

    public static Contrat toContrat(ContratRequest r, boolean avecId) {
        Contrat c = new Contrat();
        if (avecId) {
            c.setIdContrat(r.idContrat());
        }
        c.setDateSignature(r.dateSignature());
        c.setMontantTotal(r.montantTotal());
        c.setValide(r.valide());
        c.setReservation(reservationRef(r.reservationId()));
        return c;
    }

    public static Employe toEmploye(EmployeRequest r, boolean avecId) {
        Employe e = new Employe();
        if (avecId) {
            e.setIdEmploye(r.idEmploye());
        }
        e.setNom(r.nom());
        e.setPrenom(r.prenom());
        e.setRole(r.role());
        e.setAgence(agenceRef(r.agenceId()));
        return e;
    }

    public static Equipement toEquipement(EquipementRequest r, boolean avecId) {
        Equipement e = new Equipement();
        if (avecId) {
            e.setIdEquipement(r.idEquipement());
        }
        e.setLibelle(r.libelle());
        return e;
    }

    public static Maintenance toMaintenance(MaintenanceRequest r, boolean avecId) {
        Maintenance m = new Maintenance();
        if (avecId) {
            m.setIdMaintenance(r.idMaintenance());
        }
        m.setDateDebut(r.dateDebut());
        m.setDateFin(r.dateFin());
        m.setDescription(r.description());
        m.setVehicule(vehiculeRef(r.vehiculeId()));
        return m;
    }

    public static Paiement toPaiement(PaiementRequest r, boolean avecId) {
        Paiement p = new Paiement();
        if (avecId) {
            p.setIdPaiement(r.idPaiement());
        }
        p.setMontant(r.montant());
        p.setDatePaiement(r.datePaiement());
        p.setModePaiement(r.modePaiement());
        p.setContrat(contratRef(r.contratId()));
        return p;
    }

    public static Reservation toReservation(ReservationRequest r, boolean avecId) {
        Reservation res = new Reservation();
        if (avecId) {
            res.setIdReservation(r.idReservation());
        }
        res.setDateDebut(r.dateDebut());
        res.setDateFin(r.dateFin());
        res.setStatut(r.statut());
        res.setClient(clientRef(r.clientId()));
        res.setVehicule(vehiculeRef(r.vehiculeId()));
        return res;
    }

    public static Vehicule toVehicule(VehiculeRequest r, boolean avecId) {
        Vehicule v = new Vehicule();
        if (avecId) {
            v.setIdVehicule(r.idVehicule());
        }
        v.setImmatriculation(r.immatriculation());
        v.setMarque(r.marque());
        v.setModele(r.modele());
        v.setCategorie(r.categorie());
        v.setTarifJournalier(r.tarifJournalier());
        v.setStatut(r.statut());
        v.setAgence(agenceRef(r.agenceId()));
        if (r.equipementIds() != null) {
            List<Equipement> equipements = new ArrayList<>();
            for (Long id : r.equipementIds()) {
                equipements.add(equipementRef(id));
            }
            v.setEquipements(equipements);
        }
        return v;
    }

    private static Agence agenceRef(Long id) {
        if (id == null) {
            return null;
        }
        Agence a = new Agence();
        a.setIdAgence(id);
        return a;
    }

    private static Client clientRef(Long id) {
        if (id == null) {
            return null;
        }
        Client c = new Client();
        c.setIdClient(id);
        return c;
    }

    private static Contrat contratRef(Long id) {
        if (id == null) {
            return null;
        }
        Contrat c = new Contrat();
        c.setIdContrat(id);
        return c;
    }

    private static Equipement equipementRef(Long id) {
        Equipement e = new Equipement();
        e.setIdEquipement(id);
        return e;
    }

    private static Reservation reservationRef(Long id) {
        if (id == null) {
            return null;
        }
        Reservation r = new Reservation();
        r.setIdReservation(id);
        return r;
    }

    private static Vehicule vehiculeRef(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }
}
