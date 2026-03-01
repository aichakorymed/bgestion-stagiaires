package com.cncem.gestion.controller;

import com.cncem.gestion.entity.Enseignant;
import com.cncem.gestion.service.EnseignantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EnseignantController {

    private final EnseignantService enseignantService;

    @GetMapping
    public ResponseEntity<List<Enseignant>> findAll() {
        return ResponseEntity.ok(enseignantService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enseignant> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(enseignantService.findById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Enseignant>> search(@RequestParam String q) {
        return ResponseEntity.ok(enseignantService.search(q));
    }

    @PostMapping
    public ResponseEntity<Enseignant> create(@Valid @RequestBody Enseignant enseignant) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(enseignantService.save(enseignant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enseignant> update(
            @PathVariable Integer id,
            @Valid @RequestBody Enseignant enseignant) {
        return ResponseEntity.ok(enseignantService.update(id, enseignant));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        enseignantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}