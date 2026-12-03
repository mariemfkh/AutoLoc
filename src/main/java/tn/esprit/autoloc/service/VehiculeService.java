package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;

public interface VehiculeService {

    Vehicule create(Vehicule vehicule);

    Vehicule getById(Long id);

    List<Vehicule> getAll();

    Vehicule update(Long id, Vehicule vehicule);

    void delete(Long id);

    // ===== Atelier Keyword =====
    List<Vehicule> rechercherParMarque(String marque);                              // Scénario 1
    List<Vehicule> rechercherMarqueContenant(String chaine);                        // Scénario 5
    List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif);                     // Scénario 8
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut); // Scénario 11
    List<Vehicule> rechercherDisponiblesTriesParTarif();
    List<Vehicule> getVehiculesByAgence(Long idAgence);// Scénario 17
}