package com.portail.domain.model;

public class Role {
    private final RoleId roleId;
    private final String name;

    public Role(RoleId roleId, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom du rôle ne peut pas être vide");
        }
        this.roleId = roleId;
        this.name = name;
    }

    public RoleId getRoleId() {
        return roleId;
    }

    public String getName() {
        return name;
    }
}
