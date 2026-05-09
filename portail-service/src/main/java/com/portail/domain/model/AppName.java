package com.portail.domain.model;

public record AppName(String value) {
    public AppName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Le nom de l'application ne peut pas être vide");
        }
    }
}
