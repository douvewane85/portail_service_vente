package com.produit.domain.model;

public record CategorieId(Long value) {
    public CategorieId {
        if (value == null) {
            throw new IllegalArgumentException("CategorieId ne peut pas être null");
        }
    }
}
