package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : marque contenant une chaîne saisie
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // Scénario 8 : tarif journalier supérieur à un seuil
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : marque donnée ET statut donné
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : par statut, trié par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}