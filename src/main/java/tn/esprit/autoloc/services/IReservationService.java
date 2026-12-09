package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouter(Reservation reservation);
    Reservation modifier(Reservation reservation);
    void supprimer(Long id);
    Reservation getById(Long id);
    List<Reservation> getAll();

    // TP Keyword
    List<Reservation> getByDateDebutApres(LocalDate date);
    List<Reservation> getByDateFinAvant(LocalDate date);

    // TP JPQL
    List<Reservation> getReservationsByClient(Long idClient);
}