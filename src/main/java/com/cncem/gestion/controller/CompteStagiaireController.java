package com.cncem.gestion.controller;

import com.cncem.gestion.entity.CompteStagiaire;
import com.cncem.gestion.service.CompteStagiaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes-stagiaires")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CompteStagiaireController {

    private final CompteStagiaireService compteService;

    @GetMapping
    public ResponseEntity<List<CompteStagiaire>> findAll() {
        return ResponseEntity.ok(compteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompteStagiaire> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(compteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CompteStagiaire> create(@Valid @RequestBody CompteStagiaire compte) {
        return ResponseEntity.status(HttpStatus.CREATED).body(compteService.save(compte));
    }

    @PatchMapping("/{id}/toggle-actif")
    public ResponseEntity<CompteStagiaire> toggleActif(@PathVariable Integer id) {
        return ResponseEntity.ok(compteService.toggleActif(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        compteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
