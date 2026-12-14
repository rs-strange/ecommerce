package com.villenetsystem.ecommerce_backend.users.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidUserIdException;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserNotFoundException;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserAlreadyExistsException;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static com.villenetsystem.ecommerce_backend.users.infrastructure.controller.UserApiPaths.BASE_USER_PATH;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import({
        UserControllerTestConfig.class,
        GlobalExceptionHandler.class
})
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RegisterUserUseCase registerUserUseCase;

    @Autowired
    private FindUserByIdUseCase findUserByIdUseCase;

    private static final String VALID_EMAIL = "testValidEmail@Domain.net";

    private static final String INVALID_ID = "invalid-id";


    private String getRequestBody(boolean withEmailValid) {
        return String.format("""
                {
                    "email" : "%s"
                }
                """, withEmailValid ? VALID_EMAIL : "testInvalidEmailDomain.net");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_return_201_when_user_is_created() throws Exception {
        doNothing().when(registerUserUseCase).execute(VALID_EMAIL, "VALID");
        mockMvc.perform(post(BASE_USER_PATH).with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(getRequestBody(Boolean.TRUE)))
                .andExpect(status().isCreated());

    }

    @Test
    @WithMockUser("ADMIN")
    void should_return_400_when_user_id_is_invalid() throws Exception {
        doThrow(new InvalidUserIdException(INVALID_ID))
        
                .when(findUserByIdUseCase).execute(UUID.fromString(INVALID_ID));

        mockMvc.perform(get(BASE_USER_PATH.concat("/").concat(INVALID_ID)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_USER_ID"));
    }

    @Test
    @WithMockUser("ADMIN")
    void should_return_400_when_email_is_invalid() throws Exception {
        mockMvc.perform(post(BASE_USER_PATH).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(getRequestBody(Boolean.FALSE)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    @WithMockUser("ADMIN")
    void should_return_404_when_user_not_found() throws Exception {
        doThrow(new UserNotFoundException("uuid"))
                .when(findUserByIdUseCase)
                .execute(UUID.fromString("uuid"));

        mockMvc.perform(get(BASE_USER_PATH.concat("/uuid")).with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("USER_NOT_FOUND"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    @WithMockUser("ADMIN")
    void should_return_409_when_user_already_exists() throws Exception {
        doThrow(new UserAlreadyExistsException(VALID_EMAIL))
                .when(registerUserUseCase)
                .execute(VALID_EMAIL, "password");

        mockMvc.perform(post(BASE_USER_PATH).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(getRequestBody(Boolean.TRUE)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("USER_ALREADY_EXISTS"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteUserAsAdmin() throws Exception {
        mockMvc.perform(delete(BASE_USER_PATH.concat("/1")).with(csrf())
                ).andExpect(status().isNoContent());
    }

    @WithAnonymousUser
    @Test
    void should_register_user_without_authentication() throws Exception {
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(getRequestBody(Boolean.TRUE)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_delete_user_as_admin() throws Exception {
        mockMvc.perform(delete(BASE_USER_PATH + "/1"))
                .andExpect(status().isNoContent());
    }

}
