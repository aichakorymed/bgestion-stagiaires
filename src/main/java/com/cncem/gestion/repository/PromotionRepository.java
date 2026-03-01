package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.entity.StatutPromotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Integer> {

    // Recherche par année scolaire
    List<Promotion> findByAnneeScolaire_IdAnnee(Integer idAnnee);

    // Recherche par statut
    List<Promotion> findByStatut(StatutPromotion statut);

    // Recherche par type et année
    List<Promotion> findByTypeAndAnneeScolaire_IdAnnee(String type, Integer idAnnee);
}