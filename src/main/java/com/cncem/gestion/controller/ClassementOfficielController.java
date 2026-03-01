package com.cncem.gestion.controller;

import com.cncem.gestion.entity.ClassementOfficiel;
import com.cncem.gestion.service.ClassementOfficielService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classements")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClassementOfficielController {

    private final ClassementOfficielService classementService;

    @GetMapping("/promotion/{idPromotion}")
    public ResponseEntity<List<ClassementOfficiel>> findByPromotion(@PathVariable Integer idPromotion) {
        return ResponseEntity.ok(classementService.findByPromotion(idPromotion));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassementOfficiel> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(classementService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ClassementOfficiel> create(@Valid @RequestBody ClassementOfficiel classement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(classementService.save(classement));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassementOfficiel> update(@PathVariable Integer id, @RequestBody ClassementOfficiel classement) {
        return ResponseEntity.ok(classementService.update(id, classement));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        classementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}