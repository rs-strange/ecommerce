package com.villenetsystem.ecommerce_backend.auth.application;

import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.AuthUser;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtProvider;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.support.JstlUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

public class LoginUseCaseTest {

    private UserAuthRepository userAuthRepository;
    private PasswordEncoder passwordEncoder;
    private TokenService tokenService;

    private LoginUseCase loginUseCase;

    private static final String EMAIL = "test@Domain.net";

    private static final String PASSWORD = "password";

    @BeforeEach
    void setUp(){
        userAuthRepository = mock(UserAuthRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        tokenService = mock(TokenService.class);

        loginUseCase = new LoginUseCase(userAuthRepository, passwordEncoder, tokenService);
    }

    @Test
    void should_return_token_when_credentials_are_valid() {
        Credentials credentials = new Credentials(EMAIL, PASSWORD);

        AuthUser authUser = new AuthUser("user-id-123", EMAIL, "$encoded-password");

        given(userAuthRepository.findByEmail(EMAIL))
                .willReturn(Optional.of(authUser));

        given(passwordEncoder.matches(PASSWORD, "$encoded-password"))
                .willReturn(Boolean.TRUE);

        given(tokenService.generateToken("user-id-123", EMAIL))
                .willReturn(new AuthToken("jwt-token"));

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
                "user-id-123",
                "test@test.com",
                "$encoded-password"
        );

        given(userAuthRepository.findByEmail("test@test.com"))
                .willReturn(Optional.of(user));

        given(passwordEncoder.matches("wrong", "$encoded-password"))
                .willReturn(false);

        assertThatThrownBy(() -> loginUseCase.execute(credentials))
                .isInstanceOf(InvalidCredentialsException.class);
    }



}
