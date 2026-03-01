package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stagiaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Stagiaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_stagiaire")
    private Integer idStagiaire;

    @NotBlank(message = "Le matricule est obligatoire")
    @Column(name = "matricule", nullable = false, unique = true, length = 50)
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    @Column(name = "nom", nullable = false, length = 100,
            columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Column(name = "prenom", nullable = false, length = 100,
            columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String prenom;

    @Column(name = "nom_arabe", length = 100,
            columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String nomArabe;

    @Column(name = "prenom_arabe", length = 100,
            columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String prenomArabe;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "nationalite", length = 100)
    private String nationalite;

    @Enumerated(EnumType.STRING)
    @Column(name = "sexe", length = 10)
    private Sexe sexe;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "telephone", length = 20)
    private String telephone;

    // ✅ Champ grade ajouté
    @Column(name = "grade", length = 100,
            columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String grade;

    // ✅ Corps : Gendarme, Garde, Armée
    @Column(name = "corps", length = 50)
    private String corps;

    // ✅ Section : TER, MER, AIR
    @Column(name = "section", length = 20)
    private String section;
    // ✅ Date de recrutement
    @Column(name = "date_recrutement")
    private LocalDate dateRecrutement;


    // ✅ Champ photo
    @Column(name = "photo", length = 255)
    private String photo;

    @OneToMany(mappedBy = "stagiaire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("stagiaire")
    private List<StagiairePromotion> stagiairePromotions = new ArrayList<>();

    @OneToMany(mappedBy = "stagiaire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("stagiaire")
    private List<Note> notes = new ArrayList<>();

    @OneToOne(mappedBy = "stagiaire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("stagiaire")
    private ClassementOfficiel classementOfficiel;

    @OneToMany(mappedBy = "stagiaire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("stagiaire")
    private List<CompteStagiaire> comptesStagiaires = new ArrayList<>();

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "date_modification")
    private LocalDate dateModification;

    @PrePersist
    protected void onCreate() {
        dateCreation     = LocalDate.now();
        dateModification = LocalDate.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDate.now();
    }
}