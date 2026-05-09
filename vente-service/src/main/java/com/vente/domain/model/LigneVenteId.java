package com.vente.domain.model;

public record LigneVenteId(Long value) {
    public LigneVenteId {
        if (value == null) {
            throw new IllegalArgumentException("LigneVenteId ne peut pas être null");
        }
    }
}
