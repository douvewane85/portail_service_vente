package com.portail.infrastructure.persistence.mapper;

import com.portail.domain.model.Role;
import com.portail.domain.model.RoleId;
import com.portail.infrastructure.persistence.entity.RoleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "roleId", expression = "java(new com.portail.domain.model.RoleId(entity.getId()))")
    @Mapping(target = "name", source = "name")
    Role toDomain(RoleEntity entity);

    @Mapping(target = "id", source = "roleId.value")
    @Mapping(target = "name", source = "name")
    RoleEntity toEntity(Role domain);
}
