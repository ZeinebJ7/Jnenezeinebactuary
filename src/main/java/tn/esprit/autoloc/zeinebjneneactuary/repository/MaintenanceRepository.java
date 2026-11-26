
package tn.esprit.autoloc.zeinebjneneactuary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // 16. Maintenances entre deux dates
    List<Maintenance> findByDateFinBetween(
            LocalDate date1, LocalDate date2);
}
