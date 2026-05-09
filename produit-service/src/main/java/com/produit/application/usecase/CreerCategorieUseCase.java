package com.produit.application.usecase;

import com.produit.application.dto.CategorieRequest;
import com.produit.application.dto.CategorieResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.model.Categorie;
import com.produit.domain.model.NomCategorie;
import com.produit.domain.repository.CategorieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreerCategorieUseCase {

    private final CategorieRepository categorieRepository;
    private final ProduitDtoMapper mapper;

    public CreerCategorieUseCase(CategorieRepository categorieRepository, ProduitDtoMapper mapper) {
        this.categorieRepository = categorieRepository;
        this.mapper = mapper;
    }

    @Transactional
    public CategorieResponse execute(CategorieRequest request) {
        Categorie categorie = new Categorie(null, new NomCategorie(request.nom()));
        Categorie saved = categorieRepository.save(categorie);
        return mapper.toCategorieResponse(saved);
    }
}
