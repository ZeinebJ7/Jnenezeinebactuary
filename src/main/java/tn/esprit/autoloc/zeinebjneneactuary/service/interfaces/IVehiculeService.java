package tn.esprit.autoloc.zeinebjneneactuary.service.interfaces;

import tn.esprit.autoloc.zeinebjneneactuary.domain.Vehicule;

import java.util.Set;
import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.zeinebjneneactuary.domain.CategorieVehicule;
import tn.esprit.autoloc.zeinebjneneactuary.domain.StatutVehicule;

public interface IVehiculeService {
    Set<Vehicule> retrieveAllVehicules();
    Vehicule retrieveVehiculeById(Long id);
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);

    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherDisponibles();

    List<Vehicule> rechercherMarqueContenant(String marque);

    List<Vehicule> rechercherModeleCommencant(String modele);

    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);

    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);

    List<Vehicule> rechercherTarifSuperieurEgal(BigDecimal tarif);

    List<Vehicule> rechercherParMarqueEtStatut(
            String marque, StatutVehicule statut);

    List<Vehicule> rechercherParCategorieOu(
            CategorieVehicule categorie1, CategorieVehicule categorie2);

    List<Vehicule> rechercherParMarqueEtTarif(String marque, BigDecimal tarif);

    List<Vehicule> rechercherDisponiblesParTarifCroissant();

    List<Vehicule> rechercherParTarifDecroissant();

}
