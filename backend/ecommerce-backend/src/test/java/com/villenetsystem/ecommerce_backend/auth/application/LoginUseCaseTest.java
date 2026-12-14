package com.villenetsystem.ecommerce_backend.auth.application;

import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthUser;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Rol;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

public class LoginUseCaseTest {

    private UserAuthRepository userAuthRepository;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    private LoginUseCase loginUseCase;

    private static final String EMAIL = "test@Domain.net";

    private static final String PASSWORD = "password";

    private static final Set<Rol> roles = Set.of(Rol.ROLE_USER);

    @BeforeEach
    void setUp(){
        userAuthRepository = mock(UserAuthRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        jwtService = mock(JwtService.class);

        loginUseCase = new LoginUseCase(userAuthRepository, passwordEncoder, jwtService);
    }

    @Test
    void should_return_token_when_credentials_are_valid() {
        Credentials credentials = new Credentials(EMAIL, PASSWORD);

        AuthUser authUser = new AuthUser(null, EMAIL, "$encoded-password", roles);

        given(userAuthRepository.findByEmail(EMAIL))
                .willReturn(Optional.of(authUser));

        given(passwordEncoder.matches(PASSWORD, "$encoded-password"))
                .willReturn(Boolean.TRUE);

        given(jwtService.generateToken(UUID.fromString("user-id-123"), EMAIL, roles))
                .willReturn(new AuthToken("jwt-token").value());

        AuthToken authToken = loginUseCase.execute(credentials);

        assertThat(authToken.value()).isEqualTo("jwt-token");
    }

    @Test
    void should_throw_exception_when_email_is_invalid() {

        Credentials credentials =
                new Credentials("wrong@test.com", "password");

        given(userAuthRepository.findByEmail("wrong@test.com"))
                .willReturn(Optional.empty());

        assertThatThrownBy(() -> loginUseCase.execute(credentials))
                .isInstanceOf(InvalidCredentialsException.class);
    }

    @Test
    void should_throw_exception_when_password_is_invalid() {

        Credentials credentials =
                new Credentials("test@test.com", "wrong");

        AuthUser user = new AuthUser(
                null,
                "test@test.com",
                "$encoded-password",
                roles
        );

        given(userAuthRepository.findByEmail("test@test.com"))
                .willReturn(Optional.of(user));

        given(passwordEncoder.matches("wrong", "$encoded-password"))
                .willReturn(false);

        assertThatThrownBy(() -> loginUseCase.execute(credentials))
                .isInstanceOf(InvalidCredentialsException.class);
    }



}
