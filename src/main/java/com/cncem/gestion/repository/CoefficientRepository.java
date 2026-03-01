package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Coefficient;
import com.cncem.gestion.entity.TypeEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoefficientRepository extends JpaRepository<Coefficient, Integer> {
    List<Coefficient> findByPromotion_IdPromotion(Integer idPromotion);
    List<Coefficient> findByMatiere_IdMatiere(Integer idMatiere);
    Optional<Coefficient> findByPromotion_IdPromotionAndMatiere_IdMatiereAndTypeEvaluation(
            Integer idPromotion, Integer idMatiere, TypeEvaluation typeEvaluation);
}