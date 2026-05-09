package com.portail.application.usecase;

import com.portail.application.dto.RegisterRequest;
import com.portail.application.dto.UserResponse;
import com.portail.domain.exception.ResourceAlreadyExistsException;
import com.portail.domain.model.Email;
import com.portail.domain.model.Password;
import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.model.Username;
import com.portail.domain.repository.RoleRepository;
import com.portail.domain.repository.UserRepository;
import com.portail.domain.service.port.PasswordEncoderPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegisterUserUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderPort passwordEncoder;

    public RegisterUserUseCase(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoderPort passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse execute(RegisterRequest request) {
        Username username = new Username(request.username());
        Email email = new Email(request.email());

        if (userRepository.findByUsername(username).isPresent()) {
            throw new ResourceAlreadyExistsException("User", "username", request.username());
        }
        if (userRepository.findByEmail(email).isPresent()) {
            throw new ResourceAlreadyExistsException("User", "email", request.email());
        }

        Password password = new Password(passwordEncoder.encode(request.password()));

        List<com.portail.domain.model.RoleId> roleIds = List.of();
        if (request.roles() != null) {
            roleIds = request.roles().stream()
                    .map(name -> roleRepository.findByName(name))
                    .filter(opt -> opt.isPresent())
                    .map(opt -> opt.get().getRoleId())
                    .collect(java.util.stream.Collectors.toList());
        }

        User newUser = new User(new UserId(-1L), username, email, password, roleIds, List.of());
        
        User savedUser = userRepository.save(newUser);
        
        return new UserResponse(savedUser.getUserId().value(), savedUser.getUsername().value(), savedUser.getEmail().value());
    }
}
