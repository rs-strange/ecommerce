package com.villenetsystem.ecommerce_backend.auth.infrastructure.persistence.respository;

import com.villenetsystem.ecommerce_backend.auth.domain.model.Rol;
import jakarta.persistence.*;

import java.util.Set;
import java.util.UUID;


@Entity
    @Table(name = "auth_users")
    public class JpaAuthUserEntity {

        @Id
        @Column(nullable = false)
        private UUID id;

        @Column(nullable = false, unique = true, length = 150)
        private String email;

        @Column(nullable = false)
        private String password;

        @ElementCollection(fetch = FetchType.EAGER)
        @CollectionTable(
            name = "auth_user_roles",
            joinColumns = @JoinColumn(name = "user_id")
        )
        @Column(name = "role")
        @Enumerated(EnumType.STRING)
        private Set<Rol> roles;

        protected JpaAuthUserEntity() {}

        public JpaAuthUserEntity(
            UUID id,
            String email,
            String password,
            Set<Rol> roles) {
            this.id = id;
            this.email = email;
            this.password = password;
            this.roles = roles;
        }

        public UUID getId() {
            return id;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }

        public Set<Rol> getRoles() {
            return roles;
        }
    }
