package com.portail.interfaces.rest;

import com.portail.application.dto.LoginRequest;
import com.portail.application.dto.LoginResponse;
import com.portail.application.dto.RegisterRequest;
import com.portail.application.dto.TokenValidationResponse;
import com.portail.application.dto.UserResponse;
import com.portail.application.usecase.LoginUseCase;
import com.portail.application.usecase.RegisterUserUseCase;
import com.portail.application.usecase.ValidateTokenUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUseCase loginUseCase;
    private final ValidateTokenUseCase validateTokenUseCase;

    public AuthController(RegisterUserUseCase registerUserUseCase, LoginUseCase loginUseCase, ValidateTokenUseCase validateTokenUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUseCase = loginUseCase;
        this.validateTokenUseCase = validateTokenUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@RequestBody RegisterRequest request) {
        UserResponse response = registerUserUseCase.execute(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Utilisateur enregistré avec succès"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        LoginResponse response = loginUseCase.execute(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Connexion réussie"));
    }

    @GetMapping("/validate")
    public TokenValidationResponse validateToken(@RequestHeader("Authorization") String authHeader) {
        // Feign Client va envoyer le header complet, il faut enlever le "Bearer " s'il est présent
        String token = authHeader;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        return validateTokenUseCase.execute(token);
    }
}
