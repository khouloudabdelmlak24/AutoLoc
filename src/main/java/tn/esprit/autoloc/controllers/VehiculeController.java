package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.VehiculeRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Enums.CategorieVehicule;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    @Autowired
    private IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouter(@RequestBody VehiculeRequest vehicule) {
        return vehiculeService.ajouter(DtoMapper.toVehicule(vehicule, false));
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.getAll();
    }

    @GetMapping("/{id}")
    public Vehicule getById(@PathVariable Long id) {
        return vehiculeService.getById(id);
    }

    @PutMapping
    public Vehicule modifier(@RequestBody VehiculeRequest vehicule) {
        return vehiculeService.modifier(DtoMapper.toVehicule(vehicule, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        vehiculeService.supprimer(id);
    }

    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ---------- TP Keyword ----------

    @GetMapping("/marque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable String marque) {
        return vehiculeService.getByMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> getDisponibles() {
        return vehiculeService.getDisponibles();
    }

    @GetMapping("/marque-contient/{texte}")
    public List<Vehicule> getByMarqueContenant(@PathVariable String texte) {
        return vehiculeService.getByMarqueContenant(texte);
    }

    @GetMapping("/modele-commence/{prefixe}")
    public List<Vehicule> getByModeleCommencantPar(@PathVariable String prefixe) {
        return vehiculeService.getByModeleCommencantPar(prefixe);
    }

    @GetMapping("/tarif-superieur/{tarif}")
    public List<Vehicule> getByTarifSuperieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getByTarifSuperieurA(tarif);
    }

    @GetMapping("/tarif-inferieur/{tarif}")
    public List<Vehicule> getByTarifInferieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getByTarifInferieurA(tarif);
    }

    @GetMapping("/tarif-superieur-egal/{tarif}")
    public List<Vehicule> getByTarifSuperieurOuEgalA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getByTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marque/{marque}/disponibles")
    public List<Vehicule> getByMarqueDisponibles(@PathVariable String marque) {
        return vehiculeService.getByMarqueDisponibles(marque);
    }

    @GetMapping("/suv-ou-berline")
    public List<Vehicule> getSuvOuBerline() {
        return vehiculeService.getSuvOuBerline();
    }

    @GetMapping("/marque/{marque}/tarif-inferieur/{tarif}")
    public List<Vehicule> getByMarqueEtTarifInferieurA(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.getByMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<Vehicule> getDisponiblesTriesParTarifCroissant() {
        return vehiculeService.getDisponiblesTriesParTarifCroissant();
    }

    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> getTousTriesParTarifDecroissant() {
        return vehiculeService.getTousTriesParTarifDecroissant();
    }

    // ---------- TP JPQL ----------

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}