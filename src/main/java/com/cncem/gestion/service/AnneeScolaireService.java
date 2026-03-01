package com.cncem.gestion.service;

import com.cncem.gestion.entity.AnneeScolaire;

import java.util.List;
import java.util.Optional;

public interface AnneeScolaireService {

    AnneeScolaire createAnneeScolaire(AnneeScolaire anneeScolaire);

    List<AnneeScolaire> getAllAnneesScolaires();

    Optional<AnneeScolaire> getAnneeScolaireById(Integer id);

    AnneeScolaire updateAnneeScolaire(Integer id, AnneeScolaire anneeScolaire);

    void deleteAnneeScolaire(Integer id);

    List<AnneeScolaire> searchAnneesScolaires(String keyword);

    boolean existsByLibelle(String libelle);
}