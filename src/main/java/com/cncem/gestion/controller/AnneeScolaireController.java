package com.cncem.gestion.controller;

import com.cncem.gestion.entity.AnneeScolaire;
import com.cncem.gestion.service.AnneeScolaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annees-scolaires")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AnneeScolaireController {

    private final AnneeScolaireService anneeScolaireService;

    @PostMapping
    public ResponseEntity<AnneeScolaire> createAnneeScolaire(@Valid @RequestBody AnneeScolaire anneeScolaire) {
        try {
            AnneeScolaire created = anneeScolaireService.createAnneeScolaire(anneeScolaire);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<AnneeScolaire>> getAllAnneesScolaires() {
        List<AnneeScolaire> annees = anneeScolaireService.getAllAnneesScolaires();
        return new ResponseEntity<>(annees, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnneeScolaire> getAnneeScolaireById(@PathVariable Integer id) {
        return anneeScolaireService.getAnneeScolaireById(id)
                .map(annee -> new ResponseEntity<>(annee, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnneeScolaire> updateAnneeScolaire(
            @PathVariable Integer id,
            @Valid @RequestBody AnneeScolaire anneeScolaire) {
        try {
            AnneeScolaire updated = anneeScolaireService.updateAnneeScolaire(id, anneeScolaire);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnneeScolaire(@PathVariable Integer id) {
        try {
            anneeScolaireService.deleteAnneeScolaire(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<AnneeScolaire>> searchAnneesScolaires(@RequestParam String keyword) {
        List<AnneeScolaire> annees = anneeScolaireService.searchAnneesScolaires(keyword);
        return new ResponseEntity<>(annees, HttpStatus.OK);
    }
}