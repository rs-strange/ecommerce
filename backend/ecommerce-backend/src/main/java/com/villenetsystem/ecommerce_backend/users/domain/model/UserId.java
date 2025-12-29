package com.villenetsystem.ecommerce_backend.users.domain.model;

import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidUserIdException;

import java.util.Objects;
import java.util.UUID;

public class UserId {

    private final UUID value;

    public UserId(UUID value) {
        this.value = value;
    }

    public static UserId newId() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId from(String value){
        try{
            return new UserId(UUID.fromString(value));
        } catch (IllegalArgumentException e){
            throw new InvalidUserIdException(value);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserId)) return false;
        UserId userId = (UserId) o;
        return value.equals(userId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    public UUID value() {
        return value;
    }

}
