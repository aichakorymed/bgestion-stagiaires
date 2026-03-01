package com.cncem.gestion.service;

import com.cncem.gestion.entity.Stagiaire;
import com.cncem.gestion.repository.StagiaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StagiaireService {

    private final StagiaireRepository stagiaireRepo;

    public Stagiaire save(Stagiaire stagiaire) {
        if (stagiaireRepo.existsByMatricule(stagiaire.getMatricule())) {
            throw new RuntimeException("Matricule déjà existant : " + stagiaire.getMatricule());
        }
        return stagiaireRepo.save(stagiaire);
    }

    @Transactional(readOnly = true)
    public List<Stagiaire> findAll() { return stagiaireRepo.findAll(); }

    @Transactional(readOnly = true)
    public Stagiaire findById(Integer id) {
        return stagiaireRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable : " + id));
    }

    @Transactional(readOnly = true)
    public Optional<Stagiaire> getStagiaireById(Integer id) { return stagiaireRepo.findById(id); }

    @Transactional(readOnly = true)
    public Stagiaire findByMatricule(String matricule) {
        return stagiaireRepo.findByMatricule(matricule)
                .orElseThrow(() -> new RuntimeException("Stagiaire introuvable : " + matricule));
    }

    @Transactional(readOnly = true)
    public Optional<Stagiaire> getStagiaireByMatricule(String m) { return stagiaireRepo.findByMatricule(m); }

    @Transactional(readOnly = true)
    public boolean existsByMatricule(String matricule) { return stagiaireRepo.existsByMatricule(matricule); }

    public Stagiaire update(Integer id, Stagiaire stagiaire) {
        Stagiaire existing = findById(id);

        if (!existing.getMatricule().equals(stagiaire.getMatricule()) &&
                stagiaireRepo.existsByMatricule(stagiaire.getMatricule())) {
            throw new RuntimeException("Matricule déjà utilisé : " + stagiaire.getMatricule());
        }

        existing.setMatricule(stagiaire.getMatricule());
        existing.setNom(stagiaire.getNom());
        existing.setPrenom(stagiaire.getPrenom());
        existing.setNomArabe(stagiaire.getNomArabe());
        existing.setPrenomArabe(stagiaire.getPrenomArabe());
        existing.setDateNaissance(stagiaire.getDateNaissance());
        existing.setNationalite(stagiaire.getNationalite());
        existing.setSexe(stagiaire.getSexe());
        existing.setEmail(stagiaire.getEmail());
        existing.setTelephone(stagiaire.getTelephone());

        // ✅ Grade
        existing.setGrade(stagiaire.getGrade());
        // ✅ Corps : Gendarme, Garde, Armée
        existing.setCorps(stagiaire.getCorps());

        // ✅ Section : TER, MER, AIR
        existing.setSection(stagiaire.getSection());
        // ✅ Date de recrutement
        existing.setDateRecrutement(stagiaire.getDateRecrutement());

        // ✅ Photo : mise à jour seulement si fournie
        if (stagiaire.getPhoto() != null && !stagiaire.getPhoto().isEmpty()) {
            existing.setPhoto(stagiaire.getPhoto());
        }

        // ✅ Photo : mise à jour seulement si fournie
        if (stagiaire.getPhoto() != null && !stagiaire.getPhoto().isEmpty()) {
            existing.setPhoto(stagiaire.getPhoto());
        }

        return stagiaireRepo.save(existing);
    }

    public void delete(Integer id) {
        stagiaireRepo.delete(findById(id));
    }

    @Transactional(readOnly = true)
    public List<Stagiaire> search(String query) {
        return stagiaireRepo.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(query, query);
    }
}