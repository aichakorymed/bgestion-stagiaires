package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Integer> {
    List<Enseignant> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
    boolean existsByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);
}