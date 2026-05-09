package com.produit.interfaces.rest;

import com.produit.application.dto.CategorieRequest;
import com.produit.application.dto.CategorieResponse;
import com.produit.application.usecase.CreerCategorieUseCase;
import com.produit.domain.repository.CategorieRepository;
import com.produit.application.mapper.ProduitDtoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategorieController {

    private final CreerCategorieUseCase creerCategorieUseCase;
    private final CategorieRepository categorieRepository;
    private final ProduitDtoMapper mapper;

    public CategorieController(CreerCategorieUseCase creerCategorieUseCase, 
                               CategorieRepository categorieRepository, 
                               ProduitDtoMapper mapper) {
        this.creerCategorieUseCase = creerCategorieUseCase;
        this.categorieRepository = categorieRepository;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategorieResponse>> creer(@RequestBody CategorieRequest request) {
        CategorieResponse response = creerCategorieUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Catégorie créée"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategorieResponse>>> listAll() {
        List<CategorieResponse> response = categorieRepository.findAll().stream()
                .map(mapper::toCategorieResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(response, "Toutes les catégories"));
    }
}
