package tn.esprit.autoloc.zeinebjneneactuary.service.interfaces;

import tn.esprit.autoloc.zeinebjneneactuary.domain.Reservation;

import java.util.Set;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Set<Reservation> retrieveAllReservations();
    Reservation retrieveReservationById(Long id);
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);

    List<Reservation> rechercherApresDateDebut(LocalDate date);

    List<Reservation> rechercherAvantDateFin(LocalDate date);

}
