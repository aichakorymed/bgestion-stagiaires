package com.cncem.gestion.repository;

import com.cncem.gestion.entity.StagiairePromotion;
import com.cncem.gestion.entity.StatutStagiaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StagiairePromotionRepository extends JpaRepository<StagiairePromotion, Integer> {
    List<StagiairePromotion> findByPromotion_IdPromotion(Integer idPromotion);
    List<StagiairePromotion> findByStagiaire_IdStagiaire(Integer idStagiaire);
    List<StagiairePromotion> findByGroupePedagogique_IdGroupe(Integer idGroupe);
    List<StagiairePromotion> findByStatut(StatutStagiaire statut);
    Optional<StagiairePromotion> findByStagiaire_IdStagiaireAndPromotion_IdPromotion(Integer idStagiaire, Integer idPromotion);
    boolean existsByStagiaire_IdStagiaireAndPromotion_IdPromotion(Integer idStagiaire, Integer idPromotion);
}