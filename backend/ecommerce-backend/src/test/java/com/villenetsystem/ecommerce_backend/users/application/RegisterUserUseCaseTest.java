package com.villenetsystem.ecommerce_backend.users.application;

import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserAlreadyExistsException;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserStatus;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.USER_ALREADY_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

public class RegisterUserUseCaseTest {

    FakeUserRepository fakeUserRepository = new FakeUserRepository();
    RegisterUserUseCase useCase = new RegisterUserUseCase(fakeUserRepository);
    private final String EMAIL = "SamSepiol@ecample.com";

    @Test
    void should_register_user_when_email_is_valid() {

        useCase.execute(EMAIL);

        User savedUser = fakeUserRepository.findByEmail(EMAIL);

        assertNotNull(savedUser);
        assertEquals(EMAIL, savedUser.getEmail().getValue());
        assertEquals(UserStatus.ACTIVE, savedUser.getStatus());
        assertNotNull(savedUser.getCreatedAt());
    }

    @Test
    void should_throw_exception_when_email_already_exists() {
        useCase.execute(EMAIL);

        UserAlreadyExistsException existsException = assertThrows(UserAlreadyExistsException.class,
                () -> useCase.execute(EMAIL));

        assertEquals(USER_ALREADY_EXISTS.concat(EMAIL), existsException.getMessage());
    }

    @Test
    void should_delete_user_by_id() {

        Email email = new Email(EMAIL);

        User user = User.create(email);

        fakeUserRepository.save(user);

        assertTrue(fakeUserRepository.existsById(user.getId()));

        fakeUserRepository.deleteById(user.getId());

        assertFalse(fakeUserRepository.existsById(user.getId()));

    }
}
