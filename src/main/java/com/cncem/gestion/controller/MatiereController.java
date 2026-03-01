package com.cncem.gestion.controller;

import com.cncem.gestion.entity.Matiere;
import com.cncem.gestion.service.MatiereService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matieres")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MatiereController {

    private final MatiereService matiereService;

    @GetMapping
    public ResponseEntity<List<Matiere>> findAll() {
        return ResponseEntity.ok(matiereService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matiere> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(matiereService.findById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Matiere>> search(@RequestParam String q) {
        return ResponseEntity.ok(matiereService.search(q));
    }

    @PostMapping
    public ResponseEntity<Matiere> create(@Valid @RequestBody Matiere matiere) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matiereService.save(matiere));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Matiere> update(@PathVariable Integer id, @Valid @RequestBody Matiere matiere) {
        return ResponseEntity.ok(matiereService.update(id, matiere));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        matiereService.delete(id);
        return ResponseEntity.noContent().build();
    }
}