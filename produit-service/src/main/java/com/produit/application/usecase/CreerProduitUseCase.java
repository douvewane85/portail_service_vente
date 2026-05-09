package com.produit.application.usecase;

import com.produit.application.dto.ProduitRequest;
import com.produit.application.dto.ProduitResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.model.*;
import com.produit.domain.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreerProduitUseCase {

    private final ProduitRepository produitRepository;
    private final ProduitDtoMapper mapper;

    public CreerProduitUseCase(ProduitRepository produitRepository, ProduitDtoMapper mapper) {
        this.produitRepository = produitRepository;
        this.mapper = mapper;
    }

    @Transactional
    public ProduitResponse execute(ProduitRequest request) {
        Produit produit = new Produit(
                null,
                new NomProduit(request.nom()),
                request.description(),
                new Money(request.prix(), request.devise()),
                new Stock(request.stock()),
                new CategorieId(request.categorieId())
        );

        Produit saved = produitRepository.save(produit);
        return mapper.toResponse(saved);
    }
}
