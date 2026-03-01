package com.cncem.gestion.service;

import com.cncem.gestion.entity.EmploiDuTemps;
import com.cncem.gestion.entity.Enseignant;
import com.cncem.gestion.entity.Matiere;
import com.cncem.gestion.repository.EmploiDuTempsRepository;
import com.cncem.gestion.repository.EnseignantRepository;
import com.cncem.gestion.repository.MatiereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmploiDuTempsService {

    private final EmploiDuTempsRepository emploiRepo;
    private final EnseignantRepository enseignantRepo;
    private final MatiereRepository matiereRepo;

    public List<EmploiDuTemps> findAll() {
        return emploiRepo.findAll();
    }

    public EmploiDuTemps findById(Integer id) {
        return emploiRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Séance introuvable : " + id));
    }

    public EmploiDuTemps save(EmploiDuTemps emploi) {
        // Vérifier que l'enseignant existe
        Enseignant enseignant = enseignantRepo.findById(emploi.getEnseignant().getIdEnseignant())
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));

        // Vérifier que la matière existe
        Matiere matiere = matiereRepo.findById(emploi.getMatiere().getIdMatiere())
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));

        // Vérifier conflit horaire
        if (emploiRepo.existsByEnseignant_IdEnseignantAndJourAndSeance(
                enseignant.getIdEnseignant(), emploi.getJour(), emploi.getSeance())) {
            throw new RuntimeException("Conflit : cet enseignant a déjà une séance ce jour à cette heure !");
        }

        emploi.setEnseignant(enseignant);
        emploi.setMatiere(matiere);
        return emploiRepo.save(emploi);
    }

    public EmploiDuTemps update(Integer id, EmploiDuTemps emploi) {
        EmploiDuTemps existing = findById(id);

        // Vérifier que l'enseignant existe
        Enseignant enseignant = enseignantRepo.findById(emploi.getEnseignant().getIdEnseignant())
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));

        // Vérifier que la matière existe
        Matiere matiere = matiereRepo.findById(emploi.getMatiere().getIdMatiere())
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));

        // Vérifier conflit horaire (en excluant la séance actuelle)
        if (emploiRepo.existsByEnseignant_IdEnseignantAndJourAndSeanceAndIdNot(
                enseignant.getIdEnseignant(), emploi.getJour(), emploi.getSeance(), id)) {
            throw new RuntimeException("Conflit : cet enseignant a déjà une séance ce jour à cette heure !");
        }

        existing.setEnseignant(enseignant);
        existing.setMatiere(matiere);
        existing.setJour(emploi.getJour());
        existing.setSeance(emploi.getSeance());
        existing.setHeureDebut(emploi.getHeureDebut());
        existing.setDuree(emploi.getDuree());

        return emploiRepo.save(existing);
    }

    public void delete(Integer id) {
        emploiRepo.deleteById(id);
    }

    public List<EmploiDuTemps> search(String q) {
        return emploiRepo.search(q);
    }

    public List<EmploiDuTemps> findByJour(String jour) {
        return emploiRepo.findByJour(jour);
    }

    public List<EmploiDuTemps> findByEnseignant(Integer idEnseignant) {
        return emploiRepo.findByEnseignant_IdEnseignant(idEnseignant);
    }
}