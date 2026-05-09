package com.portail.domain.model;

public record RoleId(Long value) {
    public RoleId {
        if (value == null) {
            throw new IllegalArgumentException("RoleId ne peut pas être null");
        }
    }
}
