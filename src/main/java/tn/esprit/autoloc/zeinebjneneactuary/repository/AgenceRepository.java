
package tn.esprit.autoloc.zeinebjneneactuary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4. Agences par ville
    List<Agence> findByVille(String ville);

    // 7. Nom agence terminant par une chaine
    List<Agence> findByNomEndingWith(String nom);
}
