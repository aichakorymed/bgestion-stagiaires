package com.cncem.gestion.service;

import com.cncem.gestion.entity.ReposMedical;
import com.cncem.gestion.entity.ReposMedical.StatusRepos;
import com.cncem.gestion.repository.ReposMedicalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReposMedicalService {

    private final ReposMedicalRepository reposRepo;

    // Dossier upload - configurable dans application.properties
    @Value("${upload.path:uploads/repos-medicaux}")
    private String uploadPath;

    // ===== LISTER TOUS =====
    public List<ReposMedical> findAll() {
        return reposRepo.findAll();
    }

    // ===== TROUVER PAR ID =====
    public ReposMedical findById(Integer id) {
        return reposRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Repos médical introuvable : " + id));
    }

    // ===== CRÉER AVEC IMAGE =====
    public ReposMedical save(ReposMedical repos, MultipartFile image) throws IOException {
        if (image != null && !image.isEmpty()) {
            String imagePath = saveImage(image);
            repos.setImagePath(imagePath);
        }
        repos.setStatus(StatusRepos.EN_ATTENTE);
        return reposRepo.save(repos);
    }

    // ===== MODIFIER =====
    public ReposMedical update(Integer id, ReposMedical repos, MultipartFile image) throws IOException {
        ReposMedical existing = findById(id);

        existing.setNom(repos.getNom());
        existing.setMotif(repos.getMotif());
        existing.setDateDebut(repos.getDateDebut());
        existing.setDateFin(repos.getDateFin());

        // Si nouvelle image uploadée
        if (image != null && !image.isEmpty()) {
            // Supprimer ancienne image si elle existe
            if (existing.getImagePath() != null) {
                deleteImage(existing.getImagePath());
            }
            String imagePath = saveImage(image);
            existing.setImagePath(imagePath);
        }

        return reposRepo.save(existing);
    }

    // ===== CHANGER STATUS (Accepter / Refuser) =====
    public ReposMedical changerStatus(Integer id, StatusRepos status, String commentaire) {
        ReposMedical existing = findById(id);
        existing.setStatus(status);
        existing.setCommentaire(commentaire);
        return reposRepo.save(existing);
    }

    // ===== SUPPRIMER =====
    public void delete(Integer id) {
        ReposMedical existing = findById(id);
        // Supprimer l'image associée
        if (existing.getImagePath() != null) {
            deleteImage(existing.getImagePath());
        }
        reposRepo.deleteById(id);
    }

    // ===== RECHERCHE =====
    public List<ReposMedical> search(String q) {
        return reposRepo.search(q);
    }

    // ===== FILTRER PAR STATUS =====
    public List<ReposMedical> findByStatus(StatusRepos status) {
        return reposRepo.findByStatus(status);
    }

    // ===== SAUVEGARDER IMAGE =====
    private String saveImage(MultipartFile image) throws IOException {
        // Créer le dossier si inexistant
        Path uploadDir = Paths.get(uploadPath);
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        // Générer un nom unique
        String originalName = image.getOriginalFilename();
        String extension = originalName != null && originalName.contains(".")
                ? originalName.substring(originalName.lastIndexOf("."))
                : ".jpg";
        String fileName = UUID.randomUUID().toString() + extension;

        // Sauvegarder le fichier
        Path filePath = uploadDir.resolve(fileName);
        Files.copy(image.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return fileName; // Retourner seulement le nom du fichier
    }

    // ===== SUPPRIMER IMAGE =====
    private void deleteImage(String imagePath) {
        try {
            Path filePath = Paths.get(uploadPath).resolve(imagePath);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            System.err.println("Erreur suppression image: " + e.getMessage());
        }
    }
}