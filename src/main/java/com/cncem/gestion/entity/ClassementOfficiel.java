package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Table(name = "classements_officiels",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_promotion", "id_stagiaire"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ClassementOfficiel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Min(value = 1, message = "Le rang doit être positif")
    @Column(name = "rang", nullable = false)
    private Integer rang;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"classementsOfficiels", "groupesPedagogiques", "stagiairePromotions", "coefficients", "notes", "comptesStagiaires"})
    private Promotion promotion;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_stagiaire", nullable = false)
    @JsonIgnoreProperties({"classementOfficiel", "stagiairePromotions", "notes", "comptesStagiaires"})
    private Stagiaire stagiaire;
}

