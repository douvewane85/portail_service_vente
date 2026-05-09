package com.portail.infrastructure.persistence.mapper;

import com.portail.domain.model.Application;
import com.portail.domain.model.ApplicationId;
import com.portail.domain.model.AppName;
import com.portail.domain.model.BaseUrl;
import com.portail.infrastructure.persistence.entity.ApplicationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    @Mapping(target = "applicationId", expression = "java(new com.portail.domain.model.ApplicationId(entity.getId()))")
    @Mapping(target = "appName", expression = "java(new com.portail.domain.model.AppName(entity.getName()))")
    @Mapping(target = "baseUrl", expression = "java(new com.portail.domain.model.BaseUrl(entity.getBaseUrl()))")
    Application toDomain(ApplicationEntity entity);

    @Mapping(target = "id", source = "applicationId.value")
    @Mapping(target = "name", source = "appName.value")
    @Mapping(target = "baseUrl", source = "baseUrl.value")
    ApplicationEntity toEntity(Application domain);
}
