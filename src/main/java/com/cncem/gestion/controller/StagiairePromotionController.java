package com.cncem.gestion.controller;

import com.cncem.gestion.entity.StagiairePromotion;
import com.cncem.gestion.service.StagiairePromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stagiaire-promotions")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class StagiairePromotionController {

    private final StagiairePromotionService spService;

    @GetMapping
    public ResponseEntity<List<StagiairePromotion>> findAll() {
        return ResponseEntity.ok(spService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StagiairePromotion> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(spService.findById(id));
    }

    @GetMapping("/promotion/{idPromotion}")
    public ResponseEntity<List<StagiairePromotion>> findByPromotion(@PathVariable Integer idPromotion) {
        return ResponseEntity.ok(spService.findByPromotion(idPromotion));
    }

    @GetMapping("/stagiaire/{idStagiaire}")
    public ResponseEntity<List<StagiairePromotion>> findByStagiaire(@PathVariable Integer idStagiaire) {
        return ResponseEntity.ok(spService.findByStagiaire(idStagiaire));
    }

    @PostMapping
    public ResponseEntity<StagiairePromotion> affecter(@Valid @RequestBody StagiairePromotion sp) {
        return ResponseEntity.status(HttpStatus.CREATED).body(spService.affecter(sp));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StagiairePromotion> update(@PathVariable Integer id,
                                                     @RequestBody StagiairePromotion sp) {
        return ResponseEntity.ok(spService.update(id, sp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        spService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
