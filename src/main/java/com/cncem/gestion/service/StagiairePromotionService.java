package com.cncem.gestion.service;

import com.cncem.gestion.entity.*;
import com.cncem.gestion.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StagiairePromotionService {

    private final StagiairePromotionRepository spRepo;
    private final StagiaireRepository stagiaireRepo;
    private final PromotionRepository promotionRepo;
    private final GroupePedagogiqueRepository groupeRepo;

    public List<StagiairePromotion> findAll() {
        return spRepo.findAll();
    }

    public StagiairePromotion findById(Integer id) {
        return spRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation introuvable : " + id));
    }

    public List<StagiairePromotion> findByPromotion(Integer idPromotion) {
        return spRepo.findByPromotion_IdPromotion(idPromotion);
    }

    public List<StagiairePromotion> findByStagiaire(Integer idStagiaire) {
        return spRepo.findByStagiaire_IdStagiaire(idStagiaire);
    }

    public StagiairePromotion affecter(StagiairePromotion sp) {
        // Vérifier si déjà affecté
        if (sp.getStagiaire() != null && sp.getPromotion() != null &&
                spRepo.existsByStagiaire_IdStagiaireAndPromotion_IdPromotion(
                        sp.getStagiaire().getIdStagiaire(), sp.getPromotion().getIdPromotion())) {
            throw new RuntimeException("Ce stagiaire est déjà affecté à cette promotion");
        }
        // Charger les entités
        Stagiaire stagiaire = stagiaireRepo.findById(sp.getStagiaire().getIdStagiaire())
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable"));
        Promotion promotion = promotionRepo.findById(sp.getPromotion().getIdPromotion())
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
        sp.setStagiaire(stagiaire);
        sp.setPromotion(promotion);

        if (sp.getGroupePedagogique() != null && sp.getGroupePedagogique().getIdGroupe() != null) {
            GroupePedagogique groupe = groupeRepo.findById(sp.getGroupePedagogique().getIdGroupe())
                    .orElseThrow(() -> new RuntimeException("Groupe introuvable"));
            sp.setGroupePedagogique(groupe);
        }
        return spRepo.save(sp);
    }

    public StagiairePromotion update(Integer id, StagiairePromotion sp) {
        StagiairePromotion existing = findById(id);
        existing.setStatut(sp.getStatut());
        if (sp.getGroupePedagogique() != null && sp.getGroupePedagogique().getIdGroupe() != null) {
            GroupePedagogique groupe = groupeRepo.findById(sp.getGroupePedagogique().getIdGroupe())
                    .orElseThrow(() -> new RuntimeException("Groupe introuvable"));
            existing.setGroupePedagogique(groupe);
        }
        return spRepo.save(existing);
    }

    public void delete(Integer id) {
        spRepo.deleteById(id);
    }
}