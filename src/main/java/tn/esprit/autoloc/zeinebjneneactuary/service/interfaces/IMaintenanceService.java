package tn.esprit.autoloc.zeinebjneneactuary.service.interfaces;

import tn.esprit.autoloc.zeinebjneneactuary.domain.Maintenance;
import java.util.Set;
import java.time.LocalDate;
import java.util.List;
public interface IMaintenanceService {
    Set<Maintenance> retrieveAllMaintenances();
    Maintenance retrieveMaintenanceById(Long id);
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(Long id);

    List<Maintenance> rechercherEntreDeuxDates(
            LocalDate date1, LocalDate date2);

}

