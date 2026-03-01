package com.cncem.gestion.controller;

import com.cncem.gestion.entity.Coefficient;
import com.cncem.gestion.service.CoefficientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coefficients")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CoefficientController {

    private final CoefficientService coeffService;

    @GetMapping
    public ResponseEntity<List<Coefficient>> findAll() {
        return ResponseEntity.ok(coeffService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coefficient> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(coeffService.findById(id));
    }

    @GetMapping("/promotion/{idPromotion}")
    public ResponseEntity<List<Coefficient>> findByPromotion(@PathVariable Integer idPromotion) {
        return ResponseEntity.ok(coeffService.findByPromotion(idPromotion));
    }

    @PostMapping
    public ResponseEntity<Coefficient> create(@Valid @RequestBody Coefficient coeff) {
        return ResponseEntity.status(HttpStatus.CREATED).body(coeffService.save(coeff));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coefficient> update(@PathVariable Integer id,
                                              @Valid @RequestBody Coefficient coeff) {
        return ResponseEntity.ok(coeffService.update(id, coeff));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        coeffService.delete(id);
        return ResponseEntity.noContent().build();
    }
}