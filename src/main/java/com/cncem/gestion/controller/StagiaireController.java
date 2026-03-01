package com.cncem.gestion.controller;

import com.cncem.gestion.entity.Stagiaire;
import com.cncem.gestion.service.StagiaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/stagiaires")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class StagiaireController {

    private final StagiaireService stagiaireService;

    // ✅ Dossier uploads (configurable dans application.properties)
    @Value("${upload.dir:uploads}")
    private String uploadDir;

    // ── CRUD de base ──────────────────────────────────────────────────────

    @GetMapping
    public ResponseEntity<List<Stagiaire>> findAll() {
        return ResponseEntity.ok(stagiaireService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stagiaire> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(stagiaireService.findById(id));
    }

    @GetMapping("/matricule/{matricule}")
    public ResponseEntity<Stagiaire> findByMatricule(@PathVariable String matricule) {
        return ResponseEntity.ok(stagiaireService.findByMatricule(matricule));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Stagiaire>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(stagiaireService.search(keyword));
    }

    @PostMapping
    public ResponseEntity<Stagiaire> create(@Valid @RequestBody Stagiaire stagiaire) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stagiaireService.save(stagiaire));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stagiaire> update(@PathVariable Integer id,
                                            @Valid @RequestBody Stagiaire stagiaire) {
        return ResponseEntity.ok(stagiaireService.update(id, stagiaire));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        stagiaireService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ── ✅ Upload Photo ───────────────────────────────────────────────────

    @PostMapping("/{id}/photo")
    public ResponseEntity<?> uploadPhoto(
            @PathVariable Integer id,
            @RequestParam("photo") MultipartFile file) {

        // 1. Vérifier que c'est bien une image
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Le fichier doit être une image"));
        }

        // 2. Récupérer le stagiaire
        Stagiaire stagiaire = stagiaireService.findById(id);

        try {
            // 3. Créer le dossier uploads s'il n'existe pas
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 4. Supprimer l'ancienne photo si elle existe
            if (stagiaire.getPhoto() != null && !stagiaire.getPhoto().isEmpty()) {
                String oldFileName = stagiaire.getPhoto()
                        .replace("/uploads/", "");
                Path oldFile = uploadPath.resolve(oldFileName);
                Files.deleteIfExists(oldFile);
            }

            // 5. Générer un nom de fichier unique
            String extension  = getExtension(file.getOriginalFilename());
            String fileName   = "stagiaire_" + id + "_" + UUID.randomUUID() + extension;
            Path   targetPath = uploadPath.resolve(fileName);

            // 6. Sauvegarder le fichier sur le disque
            Files.copy(file.getInputStream(), targetPath,
                    StandardCopyOption.REPLACE_EXISTING);

            // 7. Mettre à jour la base de données
            stagiaire.setPhoto("/uploads/" + fileName);
            stagiaireService.update(id, stagiaire);

            // 8. Retourner l'URL de la photo
            return ResponseEntity.ok(
                    Map.of("photoUrl", "/uploads/" + fileName)
            );

        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Erreur upload : " + e.getMessage()));
        }
    }

    // ── Utilitaire ────────────────────────────────────────────────────────

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return ".jpg";
        return filename.substring(filename.lastIndexOf("."));
    }
}