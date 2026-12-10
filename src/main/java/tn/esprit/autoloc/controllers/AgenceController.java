package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.AgenceRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    @Autowired
    private IAgenceService agenceService;

    @PostMapping
    public Agence ajouter(@RequestBody AgenceRequest agence) {
        return agenceService.ajouter(DtoMapper.toAgence(agence, false));
    }

    @GetMapping
    public List<Agence> getAll() {
        return agenceService.getAll();
    }

    @GetMapping("/{id}")
    public Agence getById(@PathVariable Long id) {
        return agenceService.getById(id);
    }

    @PutMapping
    public Agence modifier(@RequestBody AgenceRequest agence) {
        return agenceService.modifier(DtoMapper.toAgence(agence, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        agenceService.supprimer(id);
    }

    @PostMapping("/avec-vehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody AgenceRequest agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(DtoMapper.toAgence(agence, false));
    }

    // ---------- TP Keyword ----------

    @GetMapping("/ville/{ville}")
    public List<Agence> getByVille(@PathVariable String ville) {
        return agenceService.getByVille(ville);
    }

    @GetMapping("/nom-termine/{suffixe}")
    public List<Agence> getByNomSeTerminantPar(@PathVariable String suffixe) {
        return agenceService.getByNomSeTerminantPar(suffixe);
    }

    // ---------- TP JPQL ----------

    @GetMapping("/nombre-vehicules")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}