package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.ContratRequest;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.services.IContratService;
import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@AllArgsConstructor
@Tag(name="gestion des contrats")
public class ContratController {

    private final  IContratService contratService;

    @PostMapping
    public Contrat ajouter(@RequestBody ContratRequest contrat) {
        return contratService.ajouter(DtoMapper.toContrat(contrat, false));
    }

    @GetMapping
    public List<Contrat> getAll() {
        return contratService.getAll();
    }

    @GetMapping("/{id}")
    public Contrat getById(@PathVariable Long id) {
        return contratService.getById(id);
    }

    @PutMapping
    public Contrat modifier(@RequestBody ContratRequest contrat) {
        return contratService.modifier(DtoMapper.toContrat(contrat, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        contratService.supprimer(id);
    }
}