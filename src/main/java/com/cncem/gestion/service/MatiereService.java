package com.cncem.gestion.service;

import com.cncem.gestion.entity.Matiere;
import com.cncem.gestion.repository.MatiereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MatiereService {

    private final MatiereRepository matiereRepo;

    public List<Matiere> findAll() {
        return matiereRepo.findAll();
    }

    public Matiere findById(Integer id) {
        return matiereRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Matière introuvable : " + id));
    }

    public Matiere save(Matiere matiere) {
        if (matiereRepo.existsByLibelleIgnoreCase(matiere.getLibelle())) {
            throw new RuntimeException("Une matière avec ce libellé existe déjà");
        }
        return matiereRepo.save(matiere);
    }

    public Matiere update(Integer id, Matiere matiere) {
        Matiere existing = findById(id);
        existing.setLibelle(matiere.getLibelle());
        existing.setCoefficientDev(matiere.getCoefficientDev());      // ✅ ajouté
        existing.setCoefficientExamen(matiere.getCoefficientExamen()); // ✅ ajouté
        return matiereRepo.save(existing);
    }

    public void delete(Integer id) {
        matiereRepo.deleteById(id);
    }

    public List<Matiere> search(String query) {
        return matiereRepo.findByLibelleContainingIgnoreCase(query);
    }
}
