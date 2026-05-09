package com.portail.infrastructure.persistence.mapper;

import com.portail.domain.model.AppName;
import com.portail.domain.model.Application;
import com.portail.domain.model.ApplicationId;
import com.portail.domain.model.BaseUrl;
import com.portail.infrastructure.persistence.entity.ApplicationEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-09T09:00:50+0000",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ApplicationMapperImpl implements ApplicationMapper {

    @Override
    public Application toDomain(ApplicationEntity entity) {
        if ( entity == null ) {
            return null;
        }

        String description = null;

        description = entity.getDescription();

        ApplicationId applicationId = new com.portail.domain.model.ApplicationId(entity.getId());
        AppName appName = new com.portail.domain.model.AppName(entity.getName());
        BaseUrl baseUrl = new com.portail.domain.model.BaseUrl(entity.getBaseUrl());

        Application application = new Application( applicationId, appName, baseUrl, description );

        return application;
    }

    @Override
    public ApplicationEntity toEntity(Application domain) {
        if ( domain == null ) {
            return null;
        }

        ApplicationEntity.ApplicationEntityBuilder applicationEntity = ApplicationEntity.builder();

        applicationEntity.id( domainApplicationIdValue( domain ) );
        applicationEntity.name( domainAppNameValue( domain ) );
        applicationEntity.baseUrl( domainBaseUrlValue( domain ) );
        applicationEntity.description( domain.getDescription() );

        return applicationEntity.build();
    }

    private Long domainApplicationIdValue(Application application) {
        if ( application == null ) {
            return null;
        }
        ApplicationId applicationId = application.getApplicationId();
        if ( applicationId == null ) {
            return null;
        }
        Long value = applicationId.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String domainAppNameValue(Application application) {
        if ( application == null ) {
            return null;
        }
        AppName appName = application.getAppName();
        if ( appName == null ) {
            return null;
        }
        String value = appName.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String domainBaseUrlValue(Application application) {
        if ( application == null ) {
            return null;
        }
        BaseUrl baseUrl = application.getBaseUrl();
        if ( baseUrl == null ) {
            return null;
        }
        String value = baseUrl.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }
}
