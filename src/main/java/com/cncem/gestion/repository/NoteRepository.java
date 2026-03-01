package com.cncem.gestion.repository;

import com.cncem.gestion.entity.Note;
import com.cncem.gestion.entity.TypeEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Integer> {
    List<Note> findByStagiaire_IdStagiaire(Integer idStagiaire);
    List<Note> findByPromotion_IdPromotion(Integer idPromotion);
    List<Note> findByMatiere_IdMatiere(Integer idMatiere);
    List<Note> findByStagiaire_IdStagiaireAndPromotion_IdPromotion(Integer idStagiaire, Integer idPromotion);
    List<Note> findByPromotion_IdPromotionAndMatiere_IdMatiereAndTypeEvaluation(
            Integer idPromotion, Integer idMatiere, TypeEvaluation typeEvaluation);
}