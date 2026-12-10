package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.EquipementRequest;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.services.IEquipementService;
import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@AllArgsConstructor
public class EquipementController {

    private final  IEquipementService equipementService;

    @PostMapping
    public Equipement ajouter(@RequestBody EquipementRequest equipement) {
        return equipementService.ajouter(DtoMapper.toEquipement(equipement, false));
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementService.getAll();
    }

    @GetMapping("/{id}")
    public Equipement getById(@PathVariable Long id) {
        return equipementService.getById(id);
    }

    @PutMapping
    public Equipement modifier(@RequestBody EquipementRequest equipement) {
        return equipementService.modifier(DtoMapper.toEquipement(equipement, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        equipementService.supprimer(id);
    }
}