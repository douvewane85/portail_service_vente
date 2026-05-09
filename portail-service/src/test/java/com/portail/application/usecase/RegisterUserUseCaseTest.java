package com.portail.application.usecase;

import com.portail.application.dto.RegisterRequest;
import com.portail.application.dto.UserResponse;
import com.portail.domain.exception.ResourceAlreadyExistsException;
import com.portail.domain.model.Email;
import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.model.Username;
import com.portail.domain.repository.UserRepository;
import com.portail.domain.repository.RoleRepository;
import com.portail.domain.service.port.PasswordEncoderPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class RegisterUserUseCaseTest {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoderPort passwordEncoder;
    private RegisterUserUseCase registerUserUseCase;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        roleRepository = Mockito.mock(RoleRepository.class);
        passwordEncoder = Mockito.mock(PasswordEncoderPort.class);
        registerUserUseCase = new RegisterUserUseCase(userRepository, roleRepository, passwordEncoder);
    }

    @Test
    void execute_success() {
        RegisterRequest request = new RegisterRequest("newuser", "new@test.com", "pass123", List.of("ROLE_USER"));
        when(userRepository.findByUsername(new Username("newuser"))).thenReturn(Optional.empty());
        when(userRepository.findByEmail(new Email("new@test.com"))).thenReturn(Optional.empty());
        when(passwordEncoder.encode("pass123")).thenReturn("hashedPass");
        
        User savedUser = Mockito.mock(User.class);
        when(savedUser.getUserId()).thenReturn(new UserId(1L));
        when(savedUser.getUsername()).thenReturn(new Username("newuser"));
        when(savedUser.getEmail()).thenReturn(new Email("new@test.com"));
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        UserResponse response = registerUserUseCase.execute(request);

        assertEquals(1L, response.id());
        assertEquals("newuser", response.username());
        assertEquals("new@test.com", response.email());
    }

    @Test
    void execute_throwsException_whenUsernameExists() {
        RegisterRequest request = new RegisterRequest("existinguser", "new@test.com", "pass123", List.of());
        User existingUser = Mockito.mock(User.class);
        when(userRepository.findByUsername(new Username("existinguser"))).thenReturn(Optional.of(existingUser));

        assertThrows(ResourceAlreadyExistsException.class, () -> registerUserUseCase.execute(request));
    }
}
