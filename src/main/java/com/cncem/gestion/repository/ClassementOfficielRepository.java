package com.cncem.gestion.repository;

import com.cncem.gestion.entity.ClassementOfficiel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassementOfficielRepository extends JpaRepository<ClassementOfficiel, Integer> {
    List<ClassementOfficiel> findByPromotion_IdPromotionOrderByRangAsc(Integer idPromotion);
    Optional<ClassementOfficiel> findByStagiaire_IdStagiaire(Integer idStagiaire);
    Optional<ClassementOfficiel> findByPromotion_IdPromotionAndStagiaire_IdStagiaire(Integer idPromotion, Integer idStagiaire);
}