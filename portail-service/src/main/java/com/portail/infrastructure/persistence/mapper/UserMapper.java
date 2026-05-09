package com.portail.infrastructure.persistence.mapper;

import com.portail.domain.model.ApplicationId;
import com.portail.domain.model.Email;
import com.portail.domain.model.Password;
import com.portail.domain.model.RoleId;
import com.portail.domain.model.User;
import com.portail.domain.model.UserAppPermission;
import com.portail.domain.model.UserId;
import com.portail.domain.model.Username;
import com.portail.infrastructure.persistence.entity.UserAppPermissionEntity;
import com.portail.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    default User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }

        UserId userId = new UserId(entity.getId());
        Username username = new Username(entity.getUsername());
        Email email = new Email(entity.getEmail());
        Password password = new Password(entity.getPassword());

        List<RoleId> roles = entity.getRoleIds().stream()
                .map(RoleId::new)
                .collect(Collectors.toList());

        List<UserAppPermission> appPermissions = entity.getAppPermissions().stream()
                .map(permEntity -> new UserAppPermission(
                        new ApplicationId(permEntity.getApplicationId()),
                        new ArrayList<>(permEntity.getPermissions())
                ))
                .collect(Collectors.toList());

        return new User(userId, username, email, password, roles, appPermissions);
    }

    default UserEntity toEntity(User domain) {
        if (domain == null) {
            return null;
        }

        UserEntity entity = new UserEntity();
        // Skip ID mapping if it's new (indicated by -1L in our setup)
        if (domain.getUserId() != null && domain.getUserId().value() != -1L) {
            entity.setId(domain.getUserId().value());
        }
        entity.setUsername(domain.getUsername().value());
        entity.setEmail(domain.getEmail().value());
        entity.setPassword(domain.getPassword().hashedValue());

        List<Long> roleIds = domain.getRoles().stream()
                .map(RoleId::value)
                .collect(Collectors.toList());
        entity.setRoleIds(roleIds);

        List<UserAppPermissionEntity> appPermissions = domain.getAppPermissions().stream()
                .map(perm -> {
                    UserAppPermissionEntity permEntity = new UserAppPermissionEntity();
                    permEntity.setApplicationId(perm.applicationId().value());
                    permEntity.setPermissions(new ArrayList<>(perm.permissions()));
                    return permEntity;
                })
                .collect(Collectors.toList());
        entity.setAppPermissions(appPermissions);

        return entity;
    }
}
