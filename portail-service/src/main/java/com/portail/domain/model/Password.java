package com.portail.domain.model;

public record Password(String hashedValue) {

    public Password {
        if (hashedValue == null || hashedValue.isBlank()) {
            throw new IllegalArgumentException("Le mot de passe hashé ne peut pas être vide");
        }
    }
}
