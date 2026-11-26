
package tn.esprit.autoloc.zeinebjneneactuary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // 14. Reservations apres une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Reservations avant une date
    List<Reservation> findByDateFinBefore(LocalDate date);
}
