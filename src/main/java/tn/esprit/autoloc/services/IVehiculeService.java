package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouter(Vehicule vehicule);
    Vehicule modifier(Vehicule vehicule);
    void supprimer(Long id);
    Vehicule getById(Long id);
    List<Vehicule> getAll();

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // TP Keyword
    List<Vehicule> getByMarque(String marque);
    List<Vehicule> getByCategorie(CategorieVehicule categorie);
    List<Vehicule> getDisponibles();

    List<Vehicule> getByMarqueContenant(String texte);
    List<Vehicule> getByModeleCommencantPar(String prefixe);

    List<Vehicule> getByTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getByTarifInferieurA(BigDecimal tarif);
    List<Vehicule> getByTarifSuperieurOuEgalA(BigDecimal tarif);

    List<Vehicule> getByMarqueDisponibles(String marque);
    List<Vehicule> getSuvOuBerline();
    List<Vehicule> getByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);

    List<Vehicule> getDisponiblesTriesParTarifCroissant();
    List<Vehicule> getTousTriesParTarifDecroissant();

    // TP JPQL
    List<Vehicule> getVehiculesByAgence(Long idAgence);
}