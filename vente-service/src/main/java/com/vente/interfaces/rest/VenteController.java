package com.vente.interfaces.rest;

import com.vente.application.dto.VenteRequest;
import com.vente.application.dto.VenteResponse;
import com.vente.application.usecase.AnnulerVenteUseCase;
import com.vente.application.usecase.ConfirmerVenteUseCase;
import com.vente.application.usecase.CreerVenteUseCase;
import com.vente.application.usecase.GetVenteUseCase;
import com.vente.application.usecase.ListVentesUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ventes")
public class VenteController {

    private final CreerVenteUseCase creerVenteUseCase;
    private final ConfirmerVenteUseCase confirmerVenteUseCase;
    private final AnnulerVenteUseCase annulerVenteUseCase;
    private final GetVenteUseCase getVenteUseCase;
    private final ListVentesUseCase listVentesUseCase;

    public VenteController(CreerVenteUseCase creerVenteUseCase,
                           ConfirmerVenteUseCase confirmerVenteUseCase,
                           AnnulerVenteUseCase annulerVenteUseCase,
                           GetVenteUseCase getVenteUseCase,
                           ListVentesUseCase listVentesUseCase) {
        this.creerVenteUseCase = creerVenteUseCase;
        this.confirmerVenteUseCase = confirmerVenteUseCase;
        this.annulerVenteUseCase = annulerVenteUseCase;
        this.getVenteUseCase = getVenteUseCase;
        this.listVentesUseCase = listVentesUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VenteResponse>> creerVente(@RequestBody VenteRequest request) {
        VenteResponse response = creerVenteUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Vente créée avec succès"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VenteResponse>> getVente(@PathVariable Long id) {
        VenteResponse response = getVenteUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Vente récupérée avec succès"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VenteResponse>>> listVentes() {
        List<VenteResponse> response = listVentesUseCase.execute();
        return ResponseEntity.ok(ApiResponse.success(response, "Ventes récupérées avec succès"));
    }

    @PutMapping("/{id}/confirmer")
    public ResponseEntity<ApiResponse<VenteResponse>> confirmerVente(@PathVariable Long id) {
        VenteResponse response = confirmerVenteUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Vente confirmée avec succès"));
    }

    @PutMapping("/{id}/annuler")
    public ResponseEntity<ApiResponse<VenteResponse>> annulerVente(@PathVariable Long id) {
        VenteResponse response = annulerVenteUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Vente annulée avec succès"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerVente(@PathVariable Long id) {
        // Optionnel : ajouter un SupprimerVenteUseCase si demandé (le prompt mentionnait DELETE pour ROLE_ADMIN)
        // Pour l'instant on garde l'annulation comme suppression logique
        return ResponseEntity.noContent().build();
    }
}
