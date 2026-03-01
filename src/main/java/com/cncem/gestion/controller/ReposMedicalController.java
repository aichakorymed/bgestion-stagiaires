package com.cncem.gestion.controller;

import com.cncem.gestion.entity.ReposMedical;
import com.cncem.gestion.entity.ReposMedical.StatusRepos;
import com.cncem.gestion.service.ReposMedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/repos-medicaux")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ReposMedicalController {

    private final ReposMedicalService reposService;

    @Value("${upload.path:uploads/repos-medicaux}")
    private String uploadPath;

    // ===== GET ALL =====
    @GetMapping
    public ResponseEntity<List<ReposMedical>> findAll() {
        return ResponseEntity.ok(reposService.findAll());
    }

    // ===== GET BY ID =====
    @GetMapping("/{id}")
    public ResponseEntity<ReposMedical> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(reposService.findById(id));
    }

    // ===== SEARCH =====
    @GetMapping("/search")
    public ResponseEntity<List<ReposMedical>> search(@RequestParam String q) {
        return ResponseEntity.ok(reposService.search(q));
    }

    // ===== FILTER BY STATUS =====
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReposMedical>> findByStatus(@PathVariable StatusRepos status) {
        return ResponseEntity.ok(reposService.findByStatus(status));
    }

    // ===== CREATE (multipart avec image) =====
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> create(
            @RequestParam("nom") String nom,
            @RequestParam(value = "motif", required = false) String motif,
            @RequestParam(value = "dateDebut", required = false) String dateDebut,
            @RequestParam(value = "dateFin", required = false) String dateFin,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        try {
            ReposMedical repos = new ReposMedical();
            repos.setNom(nom);
            repos.setMotif(motif);
            if (dateDebut != null && !dateDebut.isEmpty())
                repos.setDateDebut(LocalDate.parse(dateDebut));
            if (dateFin != null && !dateFin.isEmpty())
                repos.setDateFin(LocalDate.parse(dateFin));

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(reposService.save(repos, image));
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Erreur upload image : " + e.getMessage());
        }
    }

    // ===== UPDATE =====
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> update(
            @PathVariable Integer id,
            @RequestParam("nom") String nom,
            @RequestParam(value = "motif", required = false) String motif,
            @RequestParam(value = "dateDebut", required = false) String dateDebut,
            @RequestParam(value = "dateFin", required = false) String dateFin,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        try {
            ReposMedical repos = new ReposMedical();
            repos.setNom(nom);
            repos.setMotif(motif);
            if (dateDebut != null && !dateDebut.isEmpty())
                repos.setDateDebut(LocalDate.parse(dateDebut));
            if (dateFin != null && !dateFin.isEmpty())
                repos.setDateFin(LocalDate.parse(dateFin));

            return ResponseEntity.ok(reposService.update(id, repos, image));
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Erreur upload image : " + e.getMessage());
        }
    }

    // ===== CHANGER STATUS (Accepter / Refuser) =====
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> changerStatus(
            @PathVariable Integer id,
            @RequestBody Map<String, String> body) {
        try {
            StatusRepos status = StatusRepos.valueOf(body.get("status"));
            String commentaire = body.getOrDefault("commentaire", "");
            return ResponseEntity.ok(reposService.changerStatus(id, status, commentaire));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Status invalide : " + e.getMessage());
        }
    }

    // ===== DELETE =====
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        reposService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ===== SERVIR L'IMAGE =====
    @GetMapping("/image/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(uploadPath).resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists()) {
                String contentType = filename.toLowerCase().endsWith(".png") ?
                        "image/png" : "image/jpeg";
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION,
                                "inline; filename=\"" + filename + "\"")
                        .body(resource);
            }
            return ResponseEntity.notFound().build();
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}