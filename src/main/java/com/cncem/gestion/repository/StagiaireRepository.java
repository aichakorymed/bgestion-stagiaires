package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Stagiaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StagiaireRepository extends JpaRepository<Stagiaire, Integer> {
    Optional<Stagiaire> findByMatricule(String matricule);
    boolean existsByMatricule(String matricule);
    List<Stagiaire> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
}