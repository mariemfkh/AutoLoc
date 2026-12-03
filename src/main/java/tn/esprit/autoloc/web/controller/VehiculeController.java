package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import tn.esprit.autoloc.service.VehiculeService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(vehicule));
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> getAll() {
        return ResponseEntity.ok(vehiculeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.update(id, vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== Atelier Keyword =====================

    // Scénario 1
    @GetMapping("/search/marque")
    public ResponseEntity<List<Vehicule>> parMarque(@RequestParam String marque) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarque(marque));
    }

    // Scénario 5
    @GetMapping("/search/marque-contient")
    public ResponseEntity<List<Vehicule>> marqueContient(@RequestParam String chaine) {
        return ResponseEntity.ok(vehiculeService.rechercherMarqueContenant(chaine));
    }

    // Scénario 8
    @GetMapping("/search/tarif-superieur")
    public ResponseEntity<List<Vehicule>> tarifSuperieur(
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherTarifSuperieurA(tarif));
    }

    // Scénario 11
    @GetMapping("/search/marque-statut")
    public ResponseEntity<List<Vehicule>> marqueEtStatut(
            @RequestParam String marque,
            @RequestParam(defaultValue = "DISPONIBLE") StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarqueEtStatut(marque, statut));
    }

    // Scénario 17
    @GetMapping("/search/disponibles-tries")
    public ResponseEntity<List<Vehicule>> disponiblesTries() {
        return ResponseEntity.ok(vehiculeService.rechercherDisponiblesTriesParTarif());
    }
    @GetMapping("/search/agence/{idAgence}")
    public ResponseEntity<List<Vehicule>> getVehiculesByAgence(@PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.getVehiculesByAgence(idAgence));
    }
}