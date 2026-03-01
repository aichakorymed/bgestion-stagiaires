package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "enseignants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_enseignant")
    private Integer idEnseignant;

    @NotBlank(message = "Le nom est obligatoire")
    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Column(name = "prenom", nullable = false, length = 100)
    private String prenom;

    @ManyToMany
    @JoinTable(
            name = "enseignant_matiere",
            joinColumns = @JoinColumn(name = "id_enseignant"),
            inverseJoinColumns = @JoinColumn(name = "id_matiere")
    )
    @JsonIgnoreProperties({"enseignants", "notes", "coefficients"})
    private List<Matiere> matieres = new ArrayList<>();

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