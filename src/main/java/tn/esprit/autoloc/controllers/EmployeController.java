package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.EmployeRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.services.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    @Autowired
    private IEmployeService employeService;

    @PostMapping
    public Employe ajouter(@RequestBody EmployeRequest employe) {
        return employeService.ajouter(DtoMapper.toEmploye(employe, false));
    }

    @GetMapping
    public List<Employe> getAll() {
        return employeService.getAll();
    }

    @GetMapping("/{id}")
    public Employe getById(@PathVariable Long id) {
        return employeService.getById(id);
    }

    @PutMapping
    public Employe modifier(@RequestBody EmployeRequest employe) {
        return employeService.modifier(DtoMapper.toEmploye(employe, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        employeService.supprimer(id);
    }

    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }

    @PutMapping("/{idEmploye}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }
}