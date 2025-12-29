package com.villenetsystem.ecommerce_backend.users.domain.model;

import java.time.Instant;

public class User {

    private final UserId id;
    private final Email email;
    private final UserStatus status;
    private final Instant createdAt;

    private User(UserId id, Email email, UserStatus status, Instant createdAt) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static User create(Email email){
        return new User(UserId.newId(),
                email,
                UserStatus.ACTIVE,
                Instant.now()
        );
    }

    public static User restore(UserId id, Email email, UserStatus status, Instant createdAt){
        return new User(id, email, status, createdAt);

    }

    public UserId getId() {
        return id;
    }

    public Email getEmail() {
        return email;
    }

    public UserStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
