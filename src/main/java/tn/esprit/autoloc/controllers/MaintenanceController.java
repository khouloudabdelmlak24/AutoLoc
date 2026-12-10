package tn.esprit.autoloc.controllers;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.services.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    public MaintenanceController(IMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping
    public Maintenance ajouter(@RequestBody Maintenance maintenance) {
        return maintenanceService.ajouter(maintenance);
    }

    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceService.getAll();
    }

    @GetMapping("/{id}")
    public Maintenance getById(@PathVariable Long id) {
        return maintenanceService.getById(id);
    }

    @PutMapping
    public Maintenance modifier(@RequestBody Maintenance maintenance) {
        return maintenanceService.modifier(maintenance);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        maintenanceService.supprimer(id);
    }

    // ---------- TP Keyword (format : 2026-11-01) ----------

    @GetMapping("/fin-entre/{debut}/{fin}")
    public List<Maintenance> getByDateFinEntre(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.getByDateFinEntre(debut, fin);
    }
}