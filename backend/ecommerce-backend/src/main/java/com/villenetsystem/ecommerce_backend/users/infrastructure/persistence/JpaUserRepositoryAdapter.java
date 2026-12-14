package com.villenetsystem.ecommerce_backend.users.infrastructure.persistence;

import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;
import com.villenetsystem.ecommerce_backend.users.infrastructure.persistence.entity.UserEntity;
import com.villenetsystem.ecommerce_backend.users.infrastructure.persistence.repository.SpringDataUserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public class JpaUserRepositoryAdapter implements UserRepository {

    private final SpringDataUserRepository repository;

    public JpaUserRepositoryAdapter(SpringDataUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existsByEmail(Email email) {
        return repository.existsByEmail(email.getValue());
    }

    @Override
    public void save(User user) {
        repository.save(toEntity(user));
    }

    @Override
    public Optional<User> findById(UserId id) {
        return repository.findById(id.value())
                .map(this::toDomain);
    }

    private UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId().value());
        entity.setEmail(user.getEmail().getValue());
        entity.setStatus(user.getStatus());
        entity.setCreatedAt(user.getCreatedAt());
        
        return entity;
    }

    private User toDomain(UserEntity entity) {
        return User.restore(
                new UserId(entity.getId()),
                new Email(entity.getEmail()),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }

    @Override
    public boolean existsById(UserId userId) {
        return repository.existsById(userId.value());
    }

    @Override
    public void deleteById(UserId userId) {
        repository.deleteById(userId.value());
    }
}
