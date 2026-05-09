package com.produit.infrastructure.persistence.repository;

import com.produit.domain.model.Categorie;
import com.produit.domain.model.CategorieId;
import com.produit.domain.repository.CategorieRepository;
import com.produit.infrastructure.persistence.entity.CategorieEntity;
import com.produit.infrastructure.persistence.mapper.ProduitEntityMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CategorieRepositoryAdapter implements CategorieRepository {

    private final JpaCategorieRepository jpaRepository;
    private final ProduitEntityMapper mapper;

    public CategorieRepositoryAdapter(JpaCategorieRepository jpaRepository, ProduitEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Categorie> findById(CategorieId id) {
        return jpaRepository.findById(id.value()).map(mapper::toCategorieDomain);
    }

    @Override
    public List<Categorie> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toCategorieDomain).collect(Collectors.toList());
    }

    @Override
    public Categorie save(Categorie categorie) {
        CategorieEntity entity = mapper.toCategorieEntity(categorie);
        CategorieEntity saved = jpaRepository.save(entity);
        return mapper.toCategorieDomain(saved);
    }
}
