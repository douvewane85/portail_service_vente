package com.produit.application.usecase;

import com.produit.application.dto.ProduitResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchProduitsUseCase {

    private final ProduitRepository produitRepository;
    private final ProduitDtoMapper mapper;

    public SearchProduitsUseCase(ProduitRepository produitRepository, ProduitDtoMapper mapper) {
        this.produitRepository = produitRepository;
        this.mapper = mapper;
    }

    public List<ProduitResponse> execute(String nom) {
        if (nom == null || nom.isBlank()) {
            return produitRepository.findAll().stream()
                    .map(mapper::toResponse)
                    .collect(Collectors.toList());
        }
        return produitRepository.findByNom(nom).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}
