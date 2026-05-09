package com.portail.domain.model;

import java.util.List;

public record AppWithPermissions(
        Application application,
        List<String> permissions
) {
    public AppWithPermissions {
        if (application == null) {
            throw new IllegalArgumentException("L'application est obligatoire");
        }
        if (permissions == null) {
            permissions = List.of();
        } else {
            permissions = List.copyOf(permissions);
        }
    }
}
