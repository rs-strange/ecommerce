package com.villenetsystem.ecommerce_backend.auth.infrastructure.security.user;

import com.villenetsystem.ecommerce_backend.auth.domain.model.Rol;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;



public class AuthenticatedUser implements UserDetails {

    private final UUID id;
    private final String email;
    private final Set<Rol> roles;

    public AuthenticatedUser(UUID id, String email, Set<Rol> roles) {
        this.id = Objects.requireNonNull(id);
        this.email = email;
        this.roles = Set.copyOf(roles);
    }

    public UUID getId() {
        return id;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream()
                .map(Rol::name)
                .map(SimpleGrantedAuthority::new)
                .toList();
    }

    @Override public String getUsername() { return email; }
    @Override public String getPassword() { return null; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}
