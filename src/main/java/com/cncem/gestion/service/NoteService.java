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
public class NoteService {

    private final NoteRepository noteRepo;
    private final StagiaireRepository stagiaireRepo;
    private final PromotionRepository promotionRepo;
    private final MatiereRepository matiereRepo;

    public List<Note> findAll() {
        return noteRepo.findAll();
    }

    public Note findById(Integer id) {
        return noteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note introuvable : " + id));
    }

    public List<Note> findByPromotion(Integer idPromotion) {
        return noteRepo.findByPromotion_IdPromotion(idPromotion);
    }

    public List<Note> findByStagiaire(Integer idStagiaire) {
        return noteRepo.findByStagiaire_IdStagiaire(idStagiaire);
    }

    public Note save(Note note) {
        Stagiaire stagiaire = stagiaireRepo.findById(note.getStagiaire().getIdStagiaire())
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable"));
        Promotion promotion = promotionRepo.findById(note.getPromotion().getIdPromotion())
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
        Matiere matiere = matiereRepo.findById(note.getMatiere().getIdMatiere())
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));
        note.setStagiaire(stagiaire);
        note.setPromotion(promotion);
        note.setMatiere(matiere);
        return noteRepo.save(note);
    }

    public Note update(Integer id, Note note) {
        Note existing = findById(id);
        existing.setValeur(note.getValeur());
        existing.setTypeEvaluation(note.getTypeEvaluation());
        return noteRepo.save(existing);
    }

    public void delete(Integer id) {
        noteRepo.deleteById(id);
    }
}
