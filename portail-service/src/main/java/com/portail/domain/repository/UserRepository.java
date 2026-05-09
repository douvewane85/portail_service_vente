package com.portail.domain.repository;

import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.model.Username;
import com.portail.domain.model.Email;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(UserId id);
    Optional<User> findByUsername(Username username);
    Optional<User> findByEmail(Email email);
    User save(User user);
}
