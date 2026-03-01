package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "groupes_pedagogiques")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class GroupePedagogique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_groupe")
    private Integer idGroupe;

    @NotBlank(message = "Le libellé est obligatoire")
    @Column(name = "libelle", nullable = false, length = 150)
    private String libelle;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_promotion", nullable = false)
    @JsonIgnoreProperties({"groupesPedagogiques", "hibernateLazyInitializer", "handler"})
    private Promotion promotion;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_professeur")
    @JsonIgnoreProperties({"groupePedagogique"})
    private ProfesseurGroupe professeurGroupe;

    @OneToMany(mappedBy = "groupePedagogique", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("groupePedagogique")
    private List<StagiairePromotion> stagiairePromotions = new ArrayList<>();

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
