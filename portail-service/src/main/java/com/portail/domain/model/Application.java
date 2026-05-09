package com.portail.domain.model;

public class Application {
    private final ApplicationId applicationId;
    private final AppName appName;
    private final BaseUrl baseUrl;
    private final String description;

    public Application(ApplicationId applicationId, AppName appName, BaseUrl baseUrl, String description) {
        if (applicationId == null || appName == null || baseUrl == null) {
            throw new IllegalArgumentException("L'identifiant, le nom et l'URL de l'application sont obligatoires");
        }
        this.applicationId = applicationId;
        this.appName = appName;
        this.baseUrl = baseUrl;
        this.description = description;
    }

    public ApplicationId getApplicationId() {
        return applicationId;
    }

    public AppName getAppName() {
        return appName;
    }

    public BaseUrl getBaseUrl() {
        return baseUrl;
    }

    public String getDescription() {
        return description;
    }
}
