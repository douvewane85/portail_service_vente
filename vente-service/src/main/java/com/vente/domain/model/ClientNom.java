package com.vente.domain.model;

public record ClientNom(String value) {
    public ClientNom {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Le nom du client ne peut pas être vide");
        }
    }
}
