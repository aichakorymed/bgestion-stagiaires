package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "emplois_du_temps")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class EmploiDuTemps {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotNull(message = "L'enseignant est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_enseignant", nullable = false)
    @JsonIgnoreProperties({"matieres", "notes", "hibernateLazyInitializer"})
    private Enseignant enseignant;

    @NotNull(message = "La matière est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_matiere", nullable = false)
    @JsonIgnoreProperties({"coefficients", "notes", "hibernateLazyInitializer"})
    private Matiere matiere;

    @NotBlank(message = "Le jour est obligatoire")
    @Column(name = "jour", nullable = false, length = 20)
    private String jour; // Lundi, Mardi, Mercredi, Jeudi, Vendredi, Samedi

    @NotBlank(message = "La séance est obligatoire")
    @Column(name = "seance", nullable = false, length = 20)
    private String seance; // Séance 1, Séance 2, Séance 3, Séance 4

    @Column(name = "heure_debut")
    private String heureDebut; // Ex: "08:00"

    @NotNull(message = "La durée est obligatoire")
    @Column(name = "duree", nullable = false)
    private Double duree; // En heures: 1, 1.5, 2, 2.5, 3

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "date_modification")
    private LocalDate dateModification;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDate.now();
        dateModification = LocalDate.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDate.now();
    }
}