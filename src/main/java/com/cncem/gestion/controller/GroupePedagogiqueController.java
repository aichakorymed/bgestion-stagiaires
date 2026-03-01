package com.cncem.gestion.controller;

import com.cncem.gestion.entity.GroupePedagogique;
import com.cncem.gestion.service.GroupePedagogiqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groupes-pedagogiques")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class GroupePedagogiqueController {

    private final GroupePedagogiqueService groupeService;

    @GetMapping
    public ResponseEntity<List<GroupePedagogique>> findAll() {
        return ResponseEntity.ok(groupeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupePedagogique> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(groupeService.findById(id));
    }

    @GetMapping("/promotion/{idPromotion}")
    public ResponseEntity<List<GroupePedagogique>> findByPromotion(@PathVariable Integer idPromotion) {
        return ResponseEntity.ok(groupeService.findByPromotion(idPromotion));
    }

    @PostMapping
    public ResponseEntity<GroupePedagogique> create(@Valid @RequestBody GroupePedagogique groupe) {
        return ResponseEntity.status(HttpStatus.CREATED).body(groupeService.save(groupe));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupePedagogique> update(@PathVariable Integer id,
                                                    @Valid @RequestBody GroupePedagogique groupe) {
        return ResponseEntity.ok(groupeService.update(id, groupe));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        groupeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
