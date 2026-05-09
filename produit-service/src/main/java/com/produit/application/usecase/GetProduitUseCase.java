package com.produit.application.usecase;

import com.produit.application.dto.ProduitResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.exception.ResourceNotFoundException;
import com.produit.domain.model.ProduitId;
import com.produit.domain.repository.ProduitRepository;
import org.springframework.stereotype.Service;

@Service
public class GetProduitUseCase {

    private final ProduitRepository produitRepository;
    private final ProduitDtoMapper mapper;

    public GetProduitUseCase(ProduitRepository produitRepository, ProduitDtoMapper mapper) {
        this.produitRepository = produitRepository;
        this.mapper = mapper;
    }

    public ProduitResponse execute(Long id) {
        return produitRepository.findById(new ProduitId(id))
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Produit", "id", id));
    }
}
