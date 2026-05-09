package com.portail.application.usecase;

import com.portail.application.dto.TokenValidationResponse;
import com.portail.domain.exception.UnauthorizedException;
import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.repository.RoleRepository;
import com.portail.domain.repository.UserRepository;
import com.portail.domain.service.AuthDomainService;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValidateTokenUseCase {

    private final AuthDomainService authDomainService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public ValidateTokenUseCase(AuthDomainService authDomainService, UserRepository userRepository, RoleRepository roleRepository) {
        this.authDomainService = authDomainService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public TokenValidationResponse execute(String token) {
        try {
            Claims claims = authDomainService.validateToken(token);
            String username = claims.getSubject();
            Long userIdValue = claims.get("userId", Long.class);
            
            UserId userId = new UserId(userIdValue);
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new UnauthorizedException("Utilisateur non trouvé"));

            List<String> roleNames = user.getRoles().stream()
                    .map(roleId -> roleRepository.findById(roleId).orElse(null))
                    .filter(role -> role != null)
                    .map(role -> role.getName())
                    .collect(Collectors.toList());

            List<String> permissions = user.getAppPermissions().stream()
                    .flatMap(appPerm -> appPerm.permissions().stream())
                    .distinct()
                    .collect(Collectors.toList());

            return new TokenValidationResponse(true, username, userIdValue, roleNames, permissions);
        } catch (Exception e) {
            return new TokenValidationResponse(false, null, null, List.of(), List.of());
        }
    }
}
