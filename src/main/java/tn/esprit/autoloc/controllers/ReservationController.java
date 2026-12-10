package tn.esprit.autoloc.controllers;

import tn.esprit.autoloc.request.DtoMapper;
import tn.esprit.autoloc.request.ReservationRequest;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    public ReservationController(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public Reservation ajouter(@RequestBody ReservationRequest reservation) {
        return reservationService.ajouter(DtoMapper.toReservation(reservation, false));
    }

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAll();
    }

    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return reservationService.getById(id);
    }

    @PutMapping
    public Reservation modifier(@RequestBody ReservationRequest reservation) {
        return reservationService.modifier(DtoMapper.toReservation(reservation, true));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        reservationService.supprimer(id);
    }

    // ---------- TP Keyword (format de la date : 2026-12-01) ----------

    @GetMapping("/debut-apres/{date}")
    public List<Reservation> getByDateDebutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getByDateDebutApres(date);
    }

    @GetMapping("/fin-avant/{date}")
    public List<Reservation> getByDateFinAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getByDateFinAvant(date);
    }

    // ---------- TP JPQL ----------

    @GetMapping("/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
}