package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "coefficients",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_promotion", "id_matiere", "type_evaluation"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Coefficient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Le type d'évaluation est obligatoire")
    @Column(name = "type_evaluation", length = 20, nullable = false)
    private TypeEvaluation typeEvaluation;

    @Min(value = 1, message = "Le coefficient doit être au moins 1")
    @Column(name = "valeur", nullable = false)
    private Integer valeur;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"coefficients", "groupesPedagogiques", "stagiairePromotions", "notes", "classementsOfficiels", "comptesStagiaires"})
    private Promotion promotion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_matiere", nullable = false)
    @JsonIgnoreProperties({"coefficients", "notes"})
    private Matiere matiere;
}

