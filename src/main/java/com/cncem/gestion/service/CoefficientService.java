package com.cncem.gestion.service;

import com.cncem.gestion.entity.Coefficient;
import com.cncem.gestion.entity.Matiere;
import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.repository.CoefficientRepository;
import com.cncem.gestion.repository.MatiereRepository;
import com.cncem.gestion.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CoefficientService {

    private final CoefficientRepository coeffRepo;
    private final PromotionRepository promotionRepo;
    private final MatiereRepository matiereRepo;

    public List<Coefficient> findAll() {
        return coeffRepo.findAll();
    }

    public Coefficient findById(Integer id) {
        return coeffRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Coefficient introuvable : " + id));
    }

    public List<Coefficient> findByPromotion(Integer idPromotion) {
        return coeffRepo.findByPromotion_IdPromotion(idPromotion);
    }

    public Coefficient save(Coefficient coeff) {
        // Vérifier unicité
        if (coeffRepo.findByPromotion_IdPromotionAndMatiere_IdMatiereAndTypeEvaluation(
                coeff.getPromotion().getIdPromotion(),
                coeff.getMatiere().getIdMatiere(),
                coeff.getTypeEvaluation()).isPresent()) {
            throw new RuntimeException("Ce coefficient existe déjà pour cette promotion/matière/type");
        }
        Promotion promotion = promotionRepo.findById(coeff.getPromotion().getIdPromotion())
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
        Matiere matiere = matiereRepo.findById(coeff.getMatiere().getIdMatiere())
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));
        coeff.setPromotion(promotion);
        coeff.setMatiere(matiere);
        return coeffRepo.save(coeff);
    }

    public Coefficient update(Integer id, Coefficient coeff) {
        Coefficient existing = findById(id);
        existing.setValeur(coeff.getValeur());
        existing.setTypeEvaluation(coeff.getTypeEvaluation());
        return coeffRepo.save(existing);
    }

    public void delete(Integer id) {
        coeffRepo.deleteById(id);
    }
}
