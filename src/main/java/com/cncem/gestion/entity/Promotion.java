package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "promotions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promotion")
    private Integer idPromotion;

    @Column(name = "libelle", length = 200)  // ✅ Plus @NotBlank
    private String libelle;

    @Column(name = "type", length = 100)
    private String type;

    @Column(name = "numero")
    private Integer numero;

    @Column(name = "date_ouverture")
    private LocalDate dateOuverture;

    @Column(name = "date_cloture")
    private LocalDate dateCloture;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 50)
    private StatutPromotion statut;

    @NotNull(message = "L'année scolaire est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)  // ✅ EAGER pour éviter proxy
    @JoinColumn(name = "id_annee", nullable = false)
    @JsonIgnoreProperties({"promotions", "hibernateLazyInitializer", "handler"})
    private AnneeScolaire anneeScolaire;

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<GroupePedagogique> groupesPedagogiques = new ArrayList<>();

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<StagiairePromotion> stagiairePromotions = new ArrayList<>();

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Coefficient> coefficients = new ArrayList<>();

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Note> notes = new ArrayList<>();

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<ClassementOfficiel> classementsOfficiels = new ArrayList<>();

    @OneToMany(mappedBy = "promotion", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<CompteStagiaire> comptesStagiaires = new ArrayList<>();

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "date_modification")
    private LocalDate dateModification;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDate.now();
        dateModification = LocalDate.now();
        // ✅ Auto-générer libelle
        if (libelle == null || libelle.isEmpty()) {
            libelle = (type != null ? type : "") + " N°" + (numero != null ? numero : "");
        }
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDate.now();
        // ✅ Mettre à jour libelle
        libelle = (type != null ? type : "") + " N°" + (numero != null ? numero : "");
    }
}