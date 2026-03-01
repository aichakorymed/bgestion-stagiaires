package com.cncem.gestion.service;

import com.cncem.gestion.entity.ProfesseurGroupe;
import com.cncem.gestion.repository.ProfesseurGroupeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfesseurGroupeService {

    private final ProfesseurGroupeRepository professeurRepo;

    public List<ProfesseurGroupe> findAll() {
        return professeurRepo.findAll();
    }

    public ProfesseurGroupe findById(Integer id) {
        return professeurRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Professeur introuvable : " + id));
    }

    public ProfesseurGroupe save(ProfesseurGroupe professeur) {
        return professeurRepo.save(professeur);
    }

    public ProfesseurGroupe update(Integer id, ProfesseurGroupe professeur) {
        ProfesseurGroupe existing = findById(id);
        existing.setNom(professeur.getNom());
        existing.setPrenom(professeur.getPrenom());
        return professeurRepo.save(existing);
    }

    public void delete(Integer id) {
        ProfesseurGroupe p = findById(id);
        professeurRepo.delete(p);
    }
}