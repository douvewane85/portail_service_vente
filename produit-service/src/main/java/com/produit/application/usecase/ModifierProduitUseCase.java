package com.produit.application.usecase;

import com.produit.application.dto.ProduitRequest;
import com.produit.application.dto.ProduitResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.exception.ResourceNotFoundException;
import com.produit.domain.model.*;
import com.produit.domain.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ModifierProduitUseCase {

    private final ProduitRepository produitRepository;
    private final ProduitDtoMapper mapper;

    public ModifierProduitUseCase(ProduitRepository produitRepository, ProduitDtoMapper mapper) {
        this.produitRepository = produitRepository;
        this.mapper = mapper;
    }

    @Transactional
    public ProduitResponse execute(Long id, ProduitRequest request) {
        Produit produit = produitRepository.findById(new ProduitId(id))
                .orElseThrow(() -> new ResourceNotFoundException("Produit", "id", id));

        produit.updateDetails(
                new NomProduit(request.nom()),
                request.description(),
                new Money(request.prix(), request.devise()),
                new CategorieId(request.categorieId())
        );
        
        // Stock update logic could be more complex (domain service), but for simplicity:
        produit.updateStock(new Stock(request.stock()));

        Produit saved = produitRepository.save(produit);
        return mapper.toResponse(saved);
    }
}
