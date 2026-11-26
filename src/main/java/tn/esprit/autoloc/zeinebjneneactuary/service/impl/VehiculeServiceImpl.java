package tn.esprit.autoloc.zeinebjneneactuary.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Vehicule;
import tn.esprit.autoloc.zeinebjneneactuary.repository.VehiculeRepository;
import tn.esprit.autoloc.zeinebjneneactuary.service.interfaces.IVehiculeService;

import java.util.HashSet;
import java.util.Set;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Equipement;
import tn.esprit.autoloc.zeinebjneneactuary.repository.EquipementRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Agence;
import tn.esprit.autoloc.zeinebjneneactuary.repository.AgenceRepository;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.zeinebjneneactuary.domain.CategorieVehicule;
import tn.esprit.autoloc.zeinebjneneactuary.domain.StatutVehicule;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {
    VehiculeRepository vehiculeRepository;

    AgenceRepository agenceRepository;


    EquipementRepository equipementRepository;

    public Set<Vehicule> retrieveAllVehicules() {
        return new HashSet<>(vehiculeRepository.findAll());
    }

    public Vehicule retrieveVehiculeById(Long id) {
        return vehiculeRepository.findById(id).get();
    }

    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Agence agence = agenceRepository.findById(idAgence).get();

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }


    // 1
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // 2
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // 3
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // 5
    public List<Vehicule> rechercherMarqueContenant(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    // 6
    public List<Vehicule> rechercherModeleCommencant(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }

    // 8
    public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // 9
    public List<Vehicule> rechercherTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    // 10
    public List<Vehicule> rechercherTarifSuperieurEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // 11
    public List<Vehicule> rechercherParMarqueEtStatut(
            String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    // 12
    public List<Vehicule> rechercherParCategorieOu(
            CategorieVehicule categorie1, CategorieVehicule categorie2) {
        return vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2);
    }

    // 13
    public List<Vehicule> rechercherParMarqueEtTarif(
            String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // 17
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(
                StatutVehicule.DISPONIBLE);
    }

    // 18
    public List<Vehicule> rechercherParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }


}
