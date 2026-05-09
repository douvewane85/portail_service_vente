package com.portail.infrastructure.persistence.repository;

import com.portail.domain.model.Application;
import com.portail.domain.model.ApplicationId;
import com.portail.domain.repository.ApplicationRepository;
import com.portail.infrastructure.persistence.entity.ApplicationEntity;
import com.portail.infrastructure.persistence.mapper.ApplicationMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ApplicationRepositoryAdapter implements ApplicationRepository {

    private final JpaApplicationRepository jpaRepository;
    private final ApplicationMapper mapper;

    public ApplicationRepositoryAdapter(JpaApplicationRepository jpaRepository, ApplicationMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Application> findById(ApplicationId id) {
        return jpaRepository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<Application> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Application save(Application application) {
        ApplicationEntity entity = mapper.toEntity(application);
        ApplicationEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}
