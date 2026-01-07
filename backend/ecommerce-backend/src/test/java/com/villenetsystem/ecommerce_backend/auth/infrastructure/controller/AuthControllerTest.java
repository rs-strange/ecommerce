package com.villenetsystem.ecommerce_backend.auth.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static com.villenetsystem.ecommerce_backend.auth.infrastructure.controller.AuthApiPaths.BASE_AUTH_PATH;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import({AuthControllerTestConfig.class, GlobalExceptionHandler.class })
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private LoginUseCase loginUseCase;

    private static final String LOGIN_PATH = BASE_AUTH_PATH + "/login";

    private static final String EMAIL = "test@Domain.net";

    private static final String PASSWORD = "password";

    private String getRequestBody(String email, String password){

        return String.format("""
        {
          "email": "%s",
          "password": "%s"
        }
        """, email, password);
    }

    @Test
    void should_return_200_and_token_when_login_is_successful() throws Exception {
        AuthToken authToken = new AuthToken("jwt-token");

        given(loginUseCase.execute(any(Credentials.class)))
                .willReturn(authToken);

        mockMvc.perform(post(LOGIN_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(getRequestBody(EMAIL, PASSWORD)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"));
    }

    @Test
    void should_return_401_when_email_is_incorrect() throws Exception {
        given(loginUseCase.execute(any(Credentials.class)))
                .willThrow(new InvalidCredentialsException());

        mockMvc.perform(post(LOGIN_PATH)
                .contentType(MediaType.APPLICATION_JSON)
                .content(getRequestBody(EMAIL, PASSWORD)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
    }

    @Test
    void should_return_400_when_request_body_is_invalid() throws Exception {

        String invalidBody = """
    {
      "email": "",
      "password": ""
    }
    """;

        mockMvc.perform(post(LOGIN_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }
}
