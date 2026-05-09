package com.vente.domain.model;

public record Quantite(int value) {
    public Quantite {
        if (value <= 0) {
            throw new IllegalArgumentException("La quantité doit être supérieure à 0");
        }
    }
}
