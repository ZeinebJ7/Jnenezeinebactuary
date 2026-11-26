package tn.esprit.autoloc.zeinebjneneactuary.web.controller;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.zeinebjneneactuary.domain.Vehicule;
import tn.esprit.autoloc.zeinebjneneactuary.service.interfaces.IVehiculeService;
import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.zeinebjneneactuary.domain.CategorieVehicule;
import tn.esprit.autoloc.zeinebjneneactuary.domain.StatutVehicule;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;

    @GetMapping("/retrieve-all-vehicules")
    public Set<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @GetMapping("/retrieve-vehicule/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.retrieveVehiculeById(id);
    }

    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/update-vehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/delete-vehicule/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }


    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/rechercher/marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/rechercher/categorie")
    public List<Vehicule> rechercherParCategorie(
            @RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/rechercher/disponibles")
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    @GetMapping("/rechercher/marque-contient")
    public List<Vehicule> rechercherMarqueContenant(@RequestParam String marque) {
        return vehiculeService.rechercherMarqueContenant(marque);
    }

    @GetMapping("/rechercher/modele-commence")
    public List<Vehicule> rechercherModeleCommencant(@RequestParam String modele) {
        return vehiculeService.rechercherModeleCommencant(modele);
    }

    @GetMapping("/rechercher/tarif-superieur")
    public List<Vehicule> rechercherTarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    @GetMapping("/rechercher/tarif-inferieur")
    public List<Vehicule> rechercherTarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieur(tarif);
    }

    @GetMapping("/rechercher/tarif-superieur-egal")
    public List<Vehicule> rechercherTarifSuperieurEgal(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurEgal(tarif);
    }

    @GetMapping("/rechercher/marque-statut")
    public List<Vehicule> rechercherParMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    @GetMapping("/rechercher/categorie-ou")
    public List<Vehicule> rechercherParCategorieOu(
            @RequestParam CategorieVehicule categorie1,
            @RequestParam CategorieVehicule categorie2) {
        return vehiculeService.rechercherParCategorieOu(categorie1, categorie2);
    }

    @GetMapping("/rechercher/marque-tarif")
    public List<Vehicule> rechercherParMarqueEtTarif(
            @RequestParam String marque,
            @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarif(marque, tarif);
    }

    @GetMapping("/rechercher/disponibles-trie")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }

    @GetMapping("/rechercher/tarif-decroissant")
    public List<Vehicule> rechercherParTarifDecroissant() {
        return vehiculeService.rechercherParTarifDecroissant();
    }


}

