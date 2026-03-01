package com.cncem.gestion.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TypePromotion {
    CEM("CEM"),
    CSEM("CSEM");


    private final String libelle;

    TypePromotion(String libelle) {
        this.libelle = libelle;
    }



    public String getLibelle() {
        return libelle;
    }

    @JsonCreator
    public static TypePromotion fromString(String value) {
        if (value == null) return null;
        for (TypePromotion type : TypePromotion.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Type invalide: " + value);
    }
}