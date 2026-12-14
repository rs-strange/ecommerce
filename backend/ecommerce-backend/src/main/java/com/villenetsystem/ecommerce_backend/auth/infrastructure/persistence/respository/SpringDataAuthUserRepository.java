package com.villenetsystem.ecommerce_backend.auth.infrastructure.persistence.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SpringDataAuthUserRepository extends JpaRepository<JpaAuthUserEntity, UUID> {

        Optional<JpaAuthUserEntity> findByEmail(String email);
}
