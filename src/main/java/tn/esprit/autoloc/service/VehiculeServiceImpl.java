package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class VehiculeServiceImpl implements VehiculeService {

    private final VehiculeRepository vehiculeRepository;

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public Vehicule create(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule getById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + id);
        }
        vehicule.setIdVehicule(id);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void delete(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Vehicule introuvable avec l'id : " + id);
        }
        vehiculeRepository.deleteById(id);
    }

    // ===================== Atelier Keyword =====================

    // Scénario 1
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // Scénario 5
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(chaine);
    }

    // Scénario 8
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // Scénario 11
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    // Scénario 17
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherDisponiblesTriesParTarif() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    // ===================== Tâches planifiées =====================

    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    @Transactional(readOnly = true)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("[ACTUALISATION] Nombre total de véhicules : {}", vehicules.size());
        log.info("[ACTUALISATION] Date et heure : {}", LocalDateTime.now().format(FORMAT));
    }

    // Question 3 : tous les lundis à 09h00
    @Scheduled(cron = "0 0 9 * * MON")
    @Transactional(readOnly = true)
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();
        log.info("========== RAPPORT HEBDOMADAIRE DES VÉHICULES ==========");
        log.info("Nombre total de véhicules : {}", total);
        log.info("Date et heure de génération : {}", LocalDateTime.now().format(FORMAT));
        log.info("========================================================");
    }
}