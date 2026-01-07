package com.villenetsystem.ecommerce_backend.users.application;

import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class FakeUserRepository implements UserRepository {

    private final Map<String, User> storage = new HashMap<>();

    @Override
    public boolean existsByEmail(Email email) {
        return storage.containsKey(email.getValue());
    }

    @Override
    public void save(User user) {
        storage.put(user.getEmail().getValue(), user);
    }

    @Override
    public Optional<User> findById(UserId id) {
        return storage.values()
                .stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean existsById(UserId userId) {
        return storage.values()
                .stream()
                .anyMatch(user -> user.getId().equals(userId));
    }

    @Override
    public void deleteById(UserId id) {
        storage.entrySet()
                .removeIf(entry -> entry.getValue().getId().equals(id));
    }

    User findByEmail(String email) {
        return storage.get(email);
    }
}
