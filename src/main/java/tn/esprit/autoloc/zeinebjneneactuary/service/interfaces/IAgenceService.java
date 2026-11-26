package tn.esprit.autoloc.zeinebjneneactuary.service.interfaces;

import tn.esprit.autoloc.zeinebjneneactuary.domain.Agence;

import java.util.Set;
import java.util.List;

public interface IAgenceService {

    Set<Agence> retrieveAllAgences();

    Agence retrieveAgenceById(Long id);

    Agence addAgence(Agence agence);

    Agence updateAgence(Agence agence);

    void deleteAgence(Long id);

    List<Agence> rechercherParVille(String ville);

    List<Agence> rechercherNomTerminePar(String nom);

}
