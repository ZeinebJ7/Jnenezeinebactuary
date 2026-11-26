
package tn.esprit.autoloc.zeinebjneneactuary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Vehicule;
import tn.esprit.autoloc.zeinebjneneactuary.domain.CategorieVehicule;
import tn.esprit.autoloc.zeinebjneneactuary.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Vehicules par marque
    List<Vehicule> findByMarque(String marque);

    // 2. Vehicules par categorie
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Vehicules disponibles
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 5. Marque contenant une chaine
    List<Vehicule> findByMarqueContaining(String marque);

    // 6. Modele commencant par une chaine
    List<Vehicule> findByModeleStartingWith(String modele);

    // 8. Tarif superieur a 100
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Tarif inferieur a 50
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10. Tarif superieur ou egal a 80
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // 11. Marque ET statut
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    // 12. Categorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2);

    // 13. Marque ET tarif inferieur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque, BigDecimal tarif);

    // 17. Disponibles par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    // 18. Tous les vehicules par tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
