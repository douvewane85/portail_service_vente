package com.portail.interfaces.rest;

import com.portail.application.dto.AppWithPermissionsResponse;
import com.portail.application.usecase.GetUserAppsUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final GetUserAppsUseCase getUserAppsUseCase;

    public UserController(GetUserAppsUseCase getUserAppsUseCase) {
        this.getUserAppsUseCase = getUserAppsUseCase;
    }

    @GetMapping("/{id}/apps")
    public ResponseEntity<ApiResponse<List<AppWithPermissionsResponse>>> getUserApps(@PathVariable Long id) {
        List<AppWithPermissionsResponse> response = getUserAppsUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Applications récupérées avec succès"));
    }
}
