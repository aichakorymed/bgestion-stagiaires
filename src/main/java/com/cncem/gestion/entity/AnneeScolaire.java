package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "annees_scolaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnneeScolaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_annee")
    private Integer idAnnee;

    @NotBlank(message = "Le libellé est obligatoire")
    @Column(name = "libelle", nullable = false, length = 100)
    private String libelle;

    @NotNull(message = "La date de début administratif est obligatoire")
    @Column(name = "date_debut_admin", nullable = false)
    private LocalDate dateDebutAdmin;

    @NotNull(message = "La date de fin administratif est obligatoire")
    @Column(name = "date_fin_admin", nullable = false)
    private LocalDate dateFinAdmin;

    @OneToMany(mappedBy = "anneeScolaire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Promotion> promotions = new ArrayList<>();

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
