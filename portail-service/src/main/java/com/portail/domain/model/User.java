package com.portail.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    private final UserId userId;
    private final Username username;
    private final Email email;
    private final Password password;
    private final List<RoleId> roles;
    private final List<UserAppPermission> appPermissions;

    public User(UserId userId, Username username, Email email, Password password, List<RoleId> roles, List<UserAppPermission> appPermissions) {
        if (userId == null || username == null || email == null || password == null) {
            throw new IllegalArgumentException("User information cannot be null");
        }
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.roles = roles != null ? new ArrayList<>(roles) : new ArrayList<>();
        this.appPermissions = appPermissions != null ? new ArrayList<>(appPermissions) : new ArrayList<>();
    }

    public UserId getUserId() {
        return userId;
    }

    public Username getUsername() {
        return username;
    }

    public Email getEmail() {
        return email;
    }

    public Password getPassword() {
        return password;
    }

    public List<RoleId> getRoles() {
        return Collections.unmodifiableList(roles);
    }

    public List<UserAppPermission> getAppPermissions() {
        return Collections.unmodifiableList(appPermissions);
    }

    public void addRole(RoleId roleId) {
        if (roleId != null && !this.roles.contains(roleId)) {
            this.roles.add(roleId);
        }
    }

    public void removeRole(RoleId roleId) {
        this.roles.remove(roleId);
    }

    public void grantAppAccess(ApplicationId appId, List<String> permissions) {
        if (appId == null) return;
        
        // Remove existing permission for this app if it exists to replace it
        this.appPermissions.removeIf(p -> p.applicationId().equals(appId));
        this.appPermissions.add(new UserAppPermission(appId, permissions));
    }

    public void revokeAppAccess(ApplicationId appId) {
        this.appPermissions.removeIf(p -> p.applicationId().equals(appId));
    }
}
