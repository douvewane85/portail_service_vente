package com.portail.domain.repository;

import com.portail.domain.model.Application;
import com.portail.domain.model.ApplicationId;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {
    Optional<Application> findById(ApplicationId id);
    List<Application> findAll();
    Application save(Application application);
}
