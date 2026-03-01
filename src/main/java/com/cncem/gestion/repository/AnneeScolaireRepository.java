package com.cncem.gestion.repository;

import com.cncem.gestion.entity.AnneeScolaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AnneeScolaireRepository extends JpaRepository<AnneeScolaire, Integer> {

    Optional<AnneeScolaire> findByLibelle(String libelle);

    List<AnneeScolaire> findByLibelleContainingIgnoreCase(String libelle);

    @Query("SELECT a FROM AnneeScolaire a WHERE :date BETWEEN a.dateDebutAdmin AND a.dateFinAdmin")
    Optional<AnneeScolaire> findByDateBetween(@Param("date") LocalDate date);

    boolean existsByLibelle(String libelle);
}