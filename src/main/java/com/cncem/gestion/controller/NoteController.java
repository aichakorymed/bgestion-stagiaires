package com.cncem.gestion.controller;

import com.cncem.gestion.entity.Note;
import com.cncem.gestion.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @GetMapping
    public ResponseEntity<List<Note>> findAll() {
        return ResponseEntity.ok(noteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(noteService.findById(id));
    }

    @GetMapping("/promotion/{idPromotion}")
    public ResponseEntity<List<Note>> findByPromotion(@PathVariable Integer idPromotion) {
        return ResponseEntity.ok(noteService.findByPromotion(idPromotion));
    }

    @GetMapping("/stagiaire/{idStagiaire}")
    public ResponseEntity<List<Note>> findByStagiaire(@PathVariable Integer idStagiaire) {
        return ResponseEntity.ok(noteService.findByStagiaire(idStagiaire));
    }

    @PostMapping
    public ResponseEntity<Note> create(@Valid @RequestBody Note note) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.save(note));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> update(@PathVariable Integer id, @Valid @RequestBody Note note) {
        return ResponseEntity.ok(noteService.update(id, note));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}