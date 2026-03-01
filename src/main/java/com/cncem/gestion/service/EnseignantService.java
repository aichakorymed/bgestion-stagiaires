package com.cncem.gestion.service;

import com.cncem.gestion.entity.Enseignant;
import com.cncem.gestion.entity.Matiere;
import com.cncem.gestion.repository.EnseignantRepository;
import com.cncem.gestion.repository.MatiereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EnseignantService {

    private final EnseignantRepository enseignantRepo;
    private final MatiereRepository matiereRepo;

    public List<Enseignant> findAll() {
        return enseignantRepo.findAll();
    }

    public Enseignant findById(Integer id) {
        return enseignantRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable : " + id));
    }

    public Enseignant save(Enseignant enseignant) {
        if (enseignantRepo.existsByNomIgnoreCaseAndPrenomIgnoreCase(
                enseignant.getNom(), enseignant.getPrenom())) {
            throw new RuntimeException("Un enseignant avec ce nom et prénom existe déjà");
        }
        // Récupérer les vraies entités Matiere depuis la DB
        List<Matiere> matieres = matiereRepo.findAllById(
                enseignant.getMatieres().stream()
                        .map(Matiere::getIdMatiere).toList()
        );
        enseignant.setMatieres(matieres);
        return enseignantRepo.save(enseignant);
    }

    public Enseignant update(Integer id, Enseignant enseignant) {
        Enseignant existing = findById(id);
        existing.setNom(enseignant.getNom());
        existing.setPrenom(enseignant.getPrenom());
        // Récupérer les vraies entités Matiere depuis la DB
        List<Matiere> matieres = matiereRepo.findAllById(
                enseignant.getMatieres().stream()
                        .map(Matiere::getIdMatiere).toList()
        );
        existing.setMatieres(matieres);
        return enseignantRepo.save(existing);
    }

    public void delete(Integer id) {
        enseignantRepo.deleteById(id);
    }

    public List<Enseignant> search(String query) {
        return enseignantRepo
                .findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(query, query);
    }
}