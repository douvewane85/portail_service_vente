package com.produit.domain.model;

public record ProduitId(Long value) {
    public ProduitId {
        if (value == null) {
            throw new IllegalArgumentException("ProduitId ne peut pas être null");
        }
    }
}
