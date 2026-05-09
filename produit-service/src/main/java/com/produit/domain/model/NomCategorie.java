package com.produit.domain.model;

public record NomCategorie(String value) {
    public NomCategorie {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Le nom de la catégorie ne peut pas être vide");
        }
    }
}
