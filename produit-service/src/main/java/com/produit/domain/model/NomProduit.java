package com.produit.domain.model;

public record NomProduit(String value) {
    public NomProduit {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit ne peut pas être vide");
        }
        if (value.length() > 150) {
            throw new IllegalArgumentException("Le nom du produit ne peut pas dépasser 150 caractères");
        }
    }
}
