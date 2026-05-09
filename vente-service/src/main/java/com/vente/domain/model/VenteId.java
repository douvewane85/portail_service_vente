package com.vente.domain.model;

public record VenteId(Long value) {
    public VenteId {
        if (value == null) {
            throw new IllegalArgumentException("VenteId ne peut pas être null");
        }
    }
}
