package com.cncem.gestion.service;

import com.cncem.gestion.entity.ClassementOfficiel;
import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.entity.Stagiaire;
import com.cncem.gestion.repository.ClassementOfficielRepository;
import com.cncem.gestion.repository.PromotionRepository;
import com.cncem.gestion.repository.StagiaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClassementOfficielService {

    private final ClassementOfficielRepository classementRepo;
    private final PromotionRepository promotionRepo;
    private final StagiaireRepository stagiaireRepo;

    public List<ClassementOfficiel> findByPromotion(Integer idPromotion) {
        return classementRepo.findByPromotion_IdPromotionOrderByRangAsc(idPromotion);
    }

    public ClassementOfficiel findById(Integer id) {
        return classementRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Classement introuvable : " + id));
    }

    public ClassementOfficiel save(ClassementOfficiel classement) {
        Promotion promotion = promotionRepo.findById(classement.getPromotion().getIdPromotion())
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
        Stagiaire stagiaire = stagiaireRepo.findById(classement.getStagiaire().getIdStagiaire())
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable"));
        classement.setPromotion(promotion);
        classement.setStagiaire(stagiaire);
        return classementRepo.save(classement);
    }

    public ClassementOfficiel update(Integer id, ClassementOfficiel classement) {
        ClassementOfficiel existing = findById(id);
        existing.setRang(classement.getRang());
        return classementRepo.save(existing);
    }

    public void delete(Integer id) {
        classementRepo.deleteById(id);
    }
}
