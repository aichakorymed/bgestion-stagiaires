package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "repos_medicaux")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ReposMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank(message = "Le nom est obligatoire")
    @Column(name = "nom", nullable = false, length = 200)
    private String nom;  // Nom du stagiaire / personne

    @Column(name = "image_path", length = 500)
    private String imagePath;  // Chemin de l'image uploadée (certificat médical)

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusRepos status = StatusRepos.EN_ATTENTE;

    @Column(name = "motif", length = 500)
    private String motif;  // Motif du repos médical

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "commentaire", length = 500)
    private String commentaire;  // Commentaire lors d'acceptation ou refus

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "date_modification")
    private LocalDate dateModification;

    // ===== ENUM STATUS =====
    public enum StatusRepos {
        EN_ATTENTE,   // En attente de traitement
        ACCEPTE,      // Repos accepté
        REFUSE        // Repos refusé
    }

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDate.now();
        dateModification = LocalDate.now();
        if (status == null) status = StatusRepos.EN_ATTENTE;
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDate.now();
    }
}