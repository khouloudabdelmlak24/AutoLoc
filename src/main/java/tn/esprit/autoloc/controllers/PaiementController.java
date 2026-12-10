package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.PaiementRequest;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.services.IPaiementService;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@AllArgsConstructor
public class PaiementController {

    private final  IPaiementService paiementService;

    @PostMapping
    public Paiement ajouter(@RequestBody PaiementRequest paiement) {
        return paiementService.ajouter(DtoMapper.toPaiement(paiement, false));
    }

    @GetMapping
    public List<Paiement> getAll() {
        return paiementService.getAll();
    }

    @GetMapping("/{id}")
    public Paiement getById(@PathVariable Long id) {
        return paiementService.getById(id);
    }

    @PutMapping
    public Paiement modifier(@RequestBody PaiementRequest paiement) {
        return paiementService.modifier(DtoMapper.toPaiement(paiement, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        paiementService.supprimer(id);
    }
}