package com.cncem.gestion.repository;

import com.cncem.gestion.entity.ReposMedical;
import com.cncem.gestion.entity.ReposMedical.StatusRepos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReposMedicalRepository extends JpaRepository<ReposMedical, Integer> {

    // Recherche par nom
    List<ReposMedical> findByNomContainingIgnoreCase(String nom);

    // Filtrer par status
    List<ReposMedical> findByStatus(StatusRepos status);

    // Recherche globale
    @Query("SELECT r FROM ReposMedical r WHERE " +
            "LOWER(r.nom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(r.motif) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<ReposMedical> search(@Param("q") String q);
}