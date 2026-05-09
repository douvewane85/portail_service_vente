package com.produit.application.mapper;

import com.produit.application.dto.CategorieResponse;
import com.produit.application.dto.ProduitResponse;
import com.produit.domain.model.Categorie;
import com.produit.domain.model.Produit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProduitDtoMapper {

    @Mapping(target = "id", source = "produitId.value")
    @Mapping(target = "nom", source = "nom.value")
    @Mapping(target = "prix", source = "prix.montant")
    @Mapping(target = "devise", source = "prix.devise")
    @Mapping(target = "stock", source = "stock.value")
    @Mapping(target = "categorieId", source = "categorieId.value")
    ProduitResponse toResponse(Produit produit);

    @Mapping(target = "id", source = "categorieId.value")
    @Mapping(target = "nom", source = "nom.value")
    CategorieResponse toCategorieResponse(Categorie categorie);
}
