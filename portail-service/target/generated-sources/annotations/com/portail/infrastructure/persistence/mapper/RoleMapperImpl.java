package com.portail.infrastructure.persistence.mapper;

import com.portail.domain.model.Role;
import com.portail.domain.model.RoleId;
import com.portail.infrastructure.persistence.entity.RoleEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-09T09:00:50+0000",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class RoleMapperImpl implements RoleMapper {

    @Override
    public Role toDomain(RoleEntity entity) {
        if ( entity == null ) {
            return null;
        }

        String name = null;

        name = entity.getName();

        RoleId roleId = new com.portail.domain.model.RoleId(entity.getId());

        Role role = new Role( roleId, name );

        return role;
    }

    @Override
    public RoleEntity toEntity(Role domain) {
        if ( domain == null ) {
            return null;
        }

        RoleEntity.RoleEntityBuilder roleEntity = RoleEntity.builder();

        roleEntity.id( domainRoleIdValue( domain ) );
        roleEntity.name( domain.getName() );

        return roleEntity.build();
    }

    private Long domainRoleIdValue(Role role) {
        if ( role == null ) {
            return null;
        }
        RoleId roleId = role.getRoleId();
        if ( roleId == null ) {
            return null;
        }
        Long value = roleId.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }
}
