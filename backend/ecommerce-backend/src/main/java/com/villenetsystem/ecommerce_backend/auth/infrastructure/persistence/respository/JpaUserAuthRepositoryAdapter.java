package com.villenetsystem.ecommerce_backend.auth.infrastructure.persistence.respository;

import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthUser;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserAuthRepositoryAdapter implements UserAuthRepository {

    private final SpringDataAuthUserRepository repository;

    public JpaUserAuthRepositoryAdapter(SpringDataAuthUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<AuthUser> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(entity -> new AuthUser(
                        entity.getId(),
                        entity.getEmail(),
                        entity.getPassword(),
                        entity.getRoles()
                ));
    }

    private AuthUser toDomain(JpaAuthUserEntity entity) {
        return new AuthUser(
                entity.getId(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getRoles()
        );
    }
}
