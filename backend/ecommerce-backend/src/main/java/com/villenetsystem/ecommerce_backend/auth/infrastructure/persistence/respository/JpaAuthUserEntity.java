package com.villenetsystem.ecommerce_backend.auth.infrastructure.persistence.respository;

import com.villenetsystem.ecommerce_backend.auth.domain.model.Role;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "auth_users")
public class JpaAuthUserEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "auth_user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;

    protected JpaAuthUserEntity() {}

    public JpaAuthUserEntity(String id, String email, String password, Set<Role> roles) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Set<Role> getRoles() { return roles; }
}
