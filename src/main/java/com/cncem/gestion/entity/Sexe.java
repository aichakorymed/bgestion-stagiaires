package com.cncem.gestion.entity;

public enum Sexe {
    MASCULIN("M", "Masculin"),
    FEMININ("F", "Féminin");

    private final String code;
    private final String libelle;

    Sexe(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }
}