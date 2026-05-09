package com.portail.application.usecase;

import com.portail.application.dto.LoginRequest;
import com.portail.application.dto.LoginResponse;
import com.portail.domain.exception.UnauthorizedException;
import com.portail.domain.model.User;
import com.portail.domain.model.Username;
import com.portail.domain.repository.UserRepository;
import com.portail.domain.service.AuthDomainService;
import org.springframework.stereotype.Service;

@Service
public class LoginUseCase {

    private final UserRepository userRepository;
    private final AuthDomainService authDomainService;

    public LoginUseCase(UserRepository userRepository, AuthDomainService authDomainService) {
        this.userRepository = userRepository;
        this.authDomainService = authDomainService;
    }

    public LoginResponse execute(LoginRequest request) {
        Username username = new Username(request.username());
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("Identifiants invalides"));

        if (!authDomainService.verifyPassword(request.password(), user)) {
            throw new UnauthorizedException("Identifiants invalides");
        }

        String accessToken = authDomainService.generateAccessToken(user);
        String refreshToken = authDomainService.generateRefreshToken(user);

        return new LoginResponse(accessToken, refreshToken);
    }
}
