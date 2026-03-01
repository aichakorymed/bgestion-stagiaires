package com.cncem.gestion.service;

import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.entity.StatutPromotion;

import java.util.List;
import java.util.Optional;

public interface PromotionService {
    Promotion createPromotion(Promotion promotion);
    List<Promotion> getAllPromotions();
    Optional<Promotion> getPromotionById(Integer id);
    Promotion updatePromotion(Integer id, Promotion promotion);
    void deletePromotion(Integer id);
    List<Promotion> getPromotionsByAnneeScolaire(Integer idAnnee);
    List<Promotion> getPromotionsByStatut(StatutPromotion statut);
}