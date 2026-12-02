package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Enums.StatutVehicule;

import tn.esprit.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouter(Vehicule vehicule);
    Vehicule modifier(Vehicule vehicule);
    void supprimer(Long id);
    Vehicule getById(Long id);
    List<Vehicule> getAll();
    List<Vehicule> getByMarque(String marque);
    List<Vehicule> getByCategorie(CategorieVehicule categorie );
    List<Vehicule> getByStatut(StatutVehicule statut);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}