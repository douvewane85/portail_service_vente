package com.produit.infrastructure.persistence.repository;

import com.produit.domain.model.CategorieId;
import com.produit.domain.model.Produit;
import com.produit.domain.model.ProduitId;
import com.produit.domain.repository.ProduitRepository;
import com.produit.infrastructure.persistence.entity.ProduitEntity;
import com.produit.infrastructure.persistence.mapper.ProduitEntityMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ProduitRepositoryAdapter implements ProduitRepository {

    private final JpaProduitRepository jpaRepository;
    private final ProduitEntityMapper mapper;

    public ProduitRepositoryAdapter(JpaProduitRepository jpaRepository, ProduitEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Produit> findById(ProduitId id) {
        return jpaRepository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<Produit> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Produit> findByNom(String nom) {
        return jpaRepository.findByNomContainingIgnoreCase(nom).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Produit> findByCategorieId(CategorieId id) {
        return jpaRepository.findByCategorieId(id.value()).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Produit save(Produit produit) {
        ProduitEntity entity = mapper.toEntity(produit);
        ProduitEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(ProduitId id) {
        jpaRepository.deleteById(id.value());
    }
}
