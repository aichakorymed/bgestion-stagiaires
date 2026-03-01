package com.cncem.gestion.repository;

import com.cncem.gestion.entity.EmploiDuTemps;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmploiDuTempsRepository extends JpaRepository<EmploiDuTemps, Integer> {

    List<EmploiDuTemps> findByJour(String jour);

    List<EmploiDuTemps> findBySeance(String seance);

    List<EmploiDuTemps> findByEnseignant_IdEnseignant(Integer idEnseignant);

    List<EmploiDuTemps> findByMatiere_IdMatiere(Integer idMatiere);

    // Vérifier conflit horaire (même enseignant, même jour, même séance)
    boolean existsByEnseignant_IdEnseignantAndJourAndSeanceAndIdNot(
            Integer idEnseignant, String jour, String seance, Integer id);

    boolean existsByEnseignant_IdEnseignantAndJourAndSeance(
            Integer idEnseignant, String jour, String seance);

    @Query("SELECT e FROM EmploiDuTemps e WHERE " +
            "LOWER(e.enseignant.nom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.enseignant.prenom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.matiere.libelle) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<EmploiDuTemps> search(@Param("q") String q);
}