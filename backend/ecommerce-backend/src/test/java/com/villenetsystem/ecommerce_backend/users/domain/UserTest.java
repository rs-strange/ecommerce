package com.villenetsystem.ecommerce_backend.users.domain;

import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void should_create_user_with_active_status_and_generated_id() {
        // given
        Email email = new Email("test@example.com");

        // when
        User user = User.create(email);

        // then
        assertNotNull(user.getId());
        assertEquals(email, user.getEmail());
        assertEquals(UserStatus.ACTIVE, user.getStatus());
        assertNotNull(user.getCreatedAt());
    }
}