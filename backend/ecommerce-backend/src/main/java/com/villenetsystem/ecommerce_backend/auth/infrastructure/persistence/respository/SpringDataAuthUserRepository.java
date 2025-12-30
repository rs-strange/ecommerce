package com.villenetsystem.ecommerce_backend.auth.infrastructure.persistence.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataAuthUserRepository extends JpaRepository<JpaAuthUserEntity, String> {

    Optional<JpaAuthUserEntity> findByEmail(String email);

}
