package com.cncem.gestion.service;

import com.cncem.gestion.entity.CompteStagiaire;
import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.entity.Stagiaire;
import com.cncem.gestion.repository.CompteStagiaireRepository;
import com.cncem.gestion.repository.PromotionRepository;
import com.cncem.gestion.repository.StagiaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompteStagiaireService {

    private final CompteStagiaireRepository compteRepo;
    private final StagiaireRepository stagiaireRepo;
    private final PromotionRepository promotionRepo;

    public List<CompteStagiaire> findAll() {
        return compteRepo.findAll();
    }

    public CompteStagiaire findById(Integer id) {
        return compteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte stagiaire introuvable : " + id));
    }

    public CompteStagiaire save(CompteStagiaire compte) {
        if (compteRepo.existsByLogin(compte.getLogin())) {
            throw new RuntimeException("Ce login est déjà utilisé");
        }
        Stagiaire stagiaire = stagiaireRepo.findById(compte.getStagiaire().getIdStagiaire())
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable"));
        Promotion promotion = promotionRepo.findById(compte.getPromotion().getIdPromotion())
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
        compte.setStagiaire(stagiaire);
        compte.setPromotion(promotion);
        return compteRepo.save(compte);
    }

    public CompteStagiaire toggleActif(Integer id) {
        CompteStagiaire c = findById(id);
        c.setActif(!c.getActif());
        return compteRepo.save(c);
    }

    public void delete(Integer id) {
        compteRepo.deleteById(id);
    }
}