package com.cncem.gestion.service.impl;

import com.cncem.gestion.entity.AnneeScolaire;
import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.entity.StatutPromotion;
import com.cncem.gestion.repository.AnneeScolaireRepository;
import com.cncem.gestion.repository.PromotionRepository;
import com.cncem.gestion.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final AnneeScolaireRepository anneeScolaireRepository;

    @Override
    public Promotion createPromotion(Promotion promotion) {
        // ✅ Récupérer l'année scolaire depuis la BDD
        if (promotion.getAnneeScolaire() == null
                || promotion.getAnneeScolaire().getIdAnnee() == null) {
            throw new IllegalArgumentException("L'année scolaire est obligatoire");
        }

        AnneeScolaire annee = anneeScolaireRepository
                .findById(promotion.getAnneeScolaire().getIdAnnee())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Année scolaire introuvable avec l'ID: "
                                + promotion.getAnneeScolaire().getIdAnnee()));

        promotion.setAnneeScolaire(annee);
        return promotionRepository.save(promotion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Promotion> getPromotionById(Integer id) {
        return promotionRepository.findById(id);
    }

    @Override
    public Promotion updatePromotion(Integer id, Promotion promotion) {
        Promotion existing = promotionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Promotion introuvable avec l'ID: " + id));

        // ✅ Mise à jour des champs
        existing.setType(promotion.getType());
        existing.setNumero(promotion.getNumero());
        existing.setDateOuverture(promotion.getDateOuverture());
        existing.setDateCloture(promotion.getDateCloture());
        existing.setStatut(promotion.getStatut());

        // ✅ Mise à jour année scolaire
        if (promotion.getAnneeScolaire() != null
                && promotion.getAnneeScolaire().getIdAnnee() != null) {
            AnneeScolaire annee = anneeScolaireRepository
                    .findById(promotion.getAnneeScolaire().getIdAnnee())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Année scolaire introuvable avec l'ID: "
                                    + promotion.getAnneeScolaire().getIdAnnee()));
            existing.setAnneeScolaire(annee);
        }

        return promotionRepository.save(existing);
    }

    @Override
    public void deletePromotion(Integer id) {
        if (!promotionRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Promotion introuvable avec l'ID: " + id);
        }
        promotionRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Promotion> getPromotionsByAnneeScolaire(Integer idAnnee) {
        return promotionRepository.findByAnneeScolaire_IdAnnee(idAnnee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Promotion> getPromotionsByStatut(StatutPromotion statut) {
        return promotionRepository.findByStatut(statut);
    }
}