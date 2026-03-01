package com.cncem.gestion.repository;

import com.cncem.gestion.entity.CompteStagiaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompteStagiaireRepository extends JpaRepository<CompteStagiaire, Integer> {
    Optional<CompteStagiaire> findByLogin(String login);
    boolean existsByLogin(String login);
    List<CompteStagiaire> findByStagiaire_IdStagiaire(Integer idStagiaire);
    List<CompteStagiaire> findByPromotion_IdPromotion(Integer idPromotion);
}