package com.cncem.gestion.controller;

import com.cncem.gestion.entity.EmploiDuTemps;
import com.cncem.gestion.service.EmploiDuTempsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emplois-du-temps")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EmploiDuTempsController {

    private final EmploiDuTempsService emploiService;

    @GetMapping
    public ResponseEntity<List<EmploiDuTemps>> findAll() {
        return ResponseEntity.ok(emploiService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmploiDuTemps> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(emploiService.findById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmploiDuTemps>> search(@RequestParam String q) {
        return ResponseEntity.ok(emploiService.search(q));
    }

    @GetMapping("/jour/{jour}")
    public ResponseEntity<List<EmploiDuTemps>> findByJour(@PathVariable String jour) {
        return ResponseEntity.ok(emploiService.findByJour(jour));
    }

    @GetMapping("/enseignant/{id}")
    public ResponseEntity<List<EmploiDuTemps>> findByEnseignant(@PathVariable Integer id) {
        return ResponseEntity.ok(emploiService.findByEnseignant(id));
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody EmploiDuTemps emploi) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(emploiService.save(emploi));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Integer id,
            @Valid @RequestBody EmploiDuTemps emploi) {
        try {
            return ResponseEntity.ok(emploiService.update(id, emploi));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        emploiService.delete(id);
        return ResponseEntity.noContent().build();
    }
}