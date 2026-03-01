package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "comptes_stagiaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CompteStagiaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Le login est obligatoire")
    @Column(name = "login", nullable = false, unique = true, length = 100)
    private String login;

    @Column(name = "mot_de_passe", length = 255)
    private String motDePasse;

    @Column(name = "actif")
    private Boolean actif = true;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_stagiaire", nullable = false)
    @JsonIgnoreProperties({"comptesStagiaires", "stagiairePromotions", "notes", "classementOfficiel"})
    private Stagiaire stagiaire;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"comptesStagiaires", "groupesPedagogiques", "stagiairePromotions", "coefficients", "notes", "classementsOfficiels"})
    private Promotion promotion;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDate.now();
    }
}
