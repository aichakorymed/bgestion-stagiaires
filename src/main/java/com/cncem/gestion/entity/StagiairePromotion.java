package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "stagiaire_promotions",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_stagiaire", "id_promotion"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class StagiairePromotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_stagiaire", nullable = false)
    @JsonIgnoreProperties({"stagiairePromotions", "notes", "classementOfficiel", "comptesStagiaires"})
    private Stagiaire stagiaire;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"stagiairePromotions", "groupesPedagogiques", "coefficients", "notes", "classementsOfficiels", "comptesStagiaires"})
    private Promotion promotion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_groupe")
    @JsonIgnoreProperties({"stagiairePromotions", "professeurGroupe"})
    private GroupePedagogique groupePedagogique;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 20)
    private StatutStagiaire statut = StatutStagiaire.ACTIF;

    @Column(name = "date_affectation")
    private LocalDate dateAffectation;

    @PrePersist
    protected void onCreate() {
        if (dateAffectation == null) dateAffectation = LocalDate.now();
    }
}
