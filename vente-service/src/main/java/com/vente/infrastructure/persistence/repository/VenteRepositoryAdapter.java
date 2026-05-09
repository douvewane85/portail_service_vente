package com.vente.infrastructure.persistence.repository;

import com.vente.domain.model.ClientNom;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;
import com.vente.domain.repository.VenteRepository;
import com.vente.infrastructure.persistence.entity.VenteEntity;
import com.vente.infrastructure.persistence.mapper.VenteEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VenteRepositoryAdapter implements VenteRepository {

    private final JpaVenteRepository jpaRepository;
    private final VenteEntityMapper mapper;

    public VenteRepositoryAdapter(JpaVenteRepository jpaRepository, VenteEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Vente> findById(VenteId id) {
        return jpaRepository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<Vente> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Vente> findByClientNom(ClientNom clientNom) {
        return jpaRepository.findByClientNom(clientNom.value()).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Vente save(Vente vente) {
        VenteEntity entity = mapper.toEntity(vente);
        VenteEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void delete(VenteId id) {
        jpaRepository.deleteById(id.value());
    }
}
