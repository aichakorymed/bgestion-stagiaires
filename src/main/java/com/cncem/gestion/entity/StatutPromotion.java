package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum StatutPromotion {
    EN_COURS("En Cours"),
    CLOTUREE("Clôturée"),
    ARCHIVEE("Archivée"); // ✅ AJOUTÉ

    private final String libelle;

    StatutPromotion(String libelle) {
        this.libelle = libelle;
    }



    public String getLibelle() {
        return libelle;
    }

    @JsonCreator
    public static StatutPromotion fromString(String value) {
        if (value == null) return null;
        for (StatutPromotion statut : StatutPromotion.values()) {
            if (statut.name().equalsIgnoreCase(value)) {
                return statut;
            }
        }
        throw new IllegalArgumentException("Statut invalide: " + value);
    }
}