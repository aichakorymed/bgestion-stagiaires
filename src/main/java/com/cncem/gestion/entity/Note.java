package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_note")
    private Integer idNote;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Le type d'évaluation est obligatoire")
    @Column(name = "type_evaluation", length = 20, nullable = false)
    private TypeEvaluation typeEvaluation;

    @NotNull(message = "La valeur est obligatoire")
    @DecimalMin(value = "0.0", message = "La note ne peut pas être négative")
    @DecimalMax(value = "20.0", message = "La note ne peut pas dépasser 20")
    @Column(name = "valeur", nullable = false, precision = 5, scale = 2)
    private BigDecimal valeur;

    @Column(name = "date_saisie")
    private LocalDateTime dateSaisie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_stagiaire", nullable = false)
    @JsonIgnoreProperties({"notes", "stagiairePromotions", "classementOfficiel", "comptesStagiaires"})
    private Stagiaire stagiaire;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"notes", "groupesPedagogiques", "stagiairePromotions", "coefficients", "classementsOfficiels", "comptesStagiaires"})
    private Promotion promotion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_matiere", nullable = false)
    @JsonIgnoreProperties({"notes", "coefficients"})
    private Matiere matiere;

    @PrePersist
    protected void onCreate() {
        if (dateSaisie == null) dateSaisie = LocalDateTime.now();
    }
}
