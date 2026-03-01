package com.cncem.gestion.controller;

import com.cncem.gestion.entity.ProfesseurGroupe;
import com.cncem.gestion.service.ProfesseurGroupeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professeurs-groupe")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProfesseurGroupeController {

    private final ProfesseurGroupeService professeurService;

    @GetMapping
    public ResponseEntity<List<ProfesseurGroupe>> findAll() {
        return ResponseEntity.ok(professeurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfesseurGroupe> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(professeurService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProfesseurGroupe> create(@Valid @RequestBody ProfesseurGroupe professeur) {
        return ResponseEntity.status(HttpStatus.CREATED).body(professeurService.save(professeur));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfesseurGroupe> update(@PathVariable Integer id,
                                                   @Valid @RequestBody ProfesseurGroupe professeur) {
        return ResponseEntity.ok(professeurService.update(id, professeur));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        professeurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
