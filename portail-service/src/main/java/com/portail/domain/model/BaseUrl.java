package com.portail.domain.model;

import java.net.MalformedURLException;
import java.net.URL;

public record BaseUrl(String value) {
    public BaseUrl {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("L'URL de base ne peut pas être vide");
        }
        try {
            new URL(value);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Format d'URL invalide : " + value);
        }
    }
}
