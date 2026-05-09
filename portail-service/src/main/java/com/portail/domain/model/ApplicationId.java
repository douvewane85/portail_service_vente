package com.portail.domain.model;

public record ApplicationId(Long value) {
    public ApplicationId {
        if (value == null) {
            throw new IllegalArgumentException("ApplicationId ne peut pas être null");
        }
    }
}
