package com.portail.domain.model;

import java.util.List;

public record UserAppPermission(ApplicationId applicationId, List<String> permissions) {
    public UserAppPermission {
        if (applicationId == null) {
            throw new IllegalArgumentException("L'applicationId est obligatoire pour la permission");
        }
        if (permissions == null) {
            permissions = List.of();
        } else {
            permissions = List.copyOf(permissions); // Immutability
        }
    }
}
