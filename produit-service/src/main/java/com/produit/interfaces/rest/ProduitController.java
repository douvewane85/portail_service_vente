package com.produit.interfaces.rest;

import com.produit.application.dto.ProduitRequest;
import com.produit.application.dto.ProduitResponse;
import com.produit.application.usecase.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final CreerProduitUseCase creerProduitUseCase;
    private final ModifierProduitUseCase modifierProduitUseCase;
    private final SupprimerProduitUseCase supprimerProduitUseCase;
    private final GetProduitUseCase getProduitUseCase;
    private final SearchProduitsUseCase searchProduitsUseCase;

    public ProduitController(CreerProduitUseCase creerProduitUseCase,
                             ModifierProduitUseCase modifierProduitUseCase,
                             SupprimerProduitUseCase supprimerProduitUseCase,
                             GetProduitUseCase getProduitUseCase,
                             SearchProduitsUseCase searchProduitsUseCase) {
        this.creerProduitUseCase = creerProduitUseCase;
        this.modifierProduitUseCase = modifierProduitUseCase;
        this.supprimerProduitUseCase = supprimerProduitUseCase;
        this.getProduitUseCase = getProduitUseCase;
        this.searchProduitsUseCase = searchProduitsUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProduitResponse>> creer(@RequestBody ProduitRequest request) {
        ProduitResponse response = creerProduitUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Produit créé"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProduitResponse>> modifier(@PathVariable Long id, @RequestBody ProduitRequest request) {
        ProduitResponse response = modifierProduitUseCase.execute(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Produit modifié"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        supprimerProduitUseCase.execute(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProduitResponse>> get(@PathVariable Long id) {
        ProduitResponse response = getProduitUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Produit trouvé"));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProduitResponse>>> search(@RequestParam(required = false) String nom) {
        List<ProduitResponse> response = searchProduitsUseCase.execute(nom);
        return ResponseEntity.ok(ApiResponse.success(response, "Recherche terminée"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProduitResponse>>> listAll() {
        List<ProduitResponse> response = searchProduitsUseCase.execute(null);
        return ResponseEntity.ok(ApiResponse.success(response, "Tous les produits"));
    }
}
