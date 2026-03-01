package com.cncem.gestion.service;

import com.cncem.gestion.entity.AnneeScolaire;
import com.cncem.gestion.repository.AnneeScolaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AnneeScolaireServiceImpl implements AnneeScolaireService {

    private final AnneeScolaireRepository anneeScolaireRepository;

    @Override
    public AnneeScolaire createAnneeScolaire(AnneeScolaire anneeScolaire) {
        if (anneeScolaireRepository.existsByLibelle(anneeScolaire.getLibelle())) {
            throw new IllegalArgumentException("Une année scolaire avec ce libellé existe déjà");
        }
        return anneeScolaireRepository.save(anneeScolaire);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnneeScolaire> getAllAnneesScolaires() {
        return anneeScolaireRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AnneeScolaire> getAnneeScolaireById(Integer id) {
        return anneeScolaireRepository.findById(id);
    }

    @Override
    public AnneeScolaire updateAnneeScolaire(Integer id, AnneeScolaire anneeScolaire) {
        AnneeScolaire existing = anneeScolaireRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Année scolaire non trouvée avec l'ID: " + id));

        if (!existing.getLibelle().equals(anneeScolaire.getLibelle()) &&
                anneeScolaireRepository.existsByLibelle(anneeScolaire.getLibelle())) {
            throw new IllegalArgumentException("Une année scolaire avec ce libellé existe déjà");
        }

        existing.setLibelle(anneeScolaire.getLibelle());
        existing.setDateDebutAdmin(anneeScolaire.getDateDebutAdmin());
        existing.setDateFinAdmin(anneeScolaire.getDateFinAdmin());

        return anneeScolaireRepository.save(existing);
    }

    @Override
    public void deleteAnneeScolaire(Integer id) {
        if (!anneeScolaireRepository.existsById(id)) {
            throw new IllegalArgumentException("Année scolaire non trouvée avec l'ID: " + id);
        }
        anneeScolaireRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnneeScolaire> searchAnneesScolaires(String keyword) {
        return anneeScolaireRepository.findByLibelleContainingIgnoreCase(keyword);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByLibelle(String libelle) {
        return anneeScolaireRepository.existsByLibelle(libelle);
    }
}