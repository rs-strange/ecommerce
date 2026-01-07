package com.villenetsystem.ecommerce_backend.users.infrastructure.controller;


import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.jwt.JwtAuthenticationFilter;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.users.application.DeleteUserUseCase;
import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.villenetsystem.ecommerce_backend.users.infrastructure.controller.UserApiPaths.BASE_USER_PATH;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import({
        SecurityConfig.class,
        TestSecurityBeansConfig.class,
        GlobalExceptionHandler.class
})
class UserSecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    /* 🔒 SOLO mockeamos dependencias, NO el filtro */
    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private LoginUseCase loginUseCase;

    /* 🔧 CASOS DE USO */
    @MockitoBean
    private RegisterUserUseCase registerUserUseCase;

    @MockitoBean
    private FindUserByIdUseCase findUserByIdUseCase;

    @MockitoBean
    private DeleteUserUseCase deleteUserUseCase;

    @Test
    @WithMockUser(roles = "USER")
    void should_return_403_when_user_is_not_admin() throws Exception {
        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_delete_user_as_admin() throws Exception {
        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void should_return_401_when_not_authenticated() throws Exception {
        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isForbidden());
    }
}
