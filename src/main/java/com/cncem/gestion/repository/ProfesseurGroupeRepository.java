package com.cncem.gestion.repository;

import com.cncem.gestion.entity.ProfesseurGroupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfesseurGroupeRepository extends JpaRepository<ProfesseurGroupe, Integer> {
    List<ProfesseurGroupe> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
}
