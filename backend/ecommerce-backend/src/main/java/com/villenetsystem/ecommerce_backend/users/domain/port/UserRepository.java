package com.villenetsystem.ecommerce_backend.users.domain.port;

import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;

import java.util.Optional;

public interface UserRepository {

    boolean existsByEmail(Email email);

    void save(User user);

    Optional<User> findById(UserId id);

    boolean existsById(UserId userId);

    void deleteById(UserId id);
}
