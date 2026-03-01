package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Integer> {
    List<Matiere> findByLibelleContainingIgnoreCase(String libelle);
    boolean existsByLibelleIgnoreCase(String libelle);
}