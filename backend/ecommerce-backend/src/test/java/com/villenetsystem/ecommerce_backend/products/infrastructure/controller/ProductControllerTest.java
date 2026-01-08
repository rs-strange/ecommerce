package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.jwt.JwtAuthenticationFilter;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.products.application.CreateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.CreateProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static com.villenetsystem.ecommerce_backend.products.infrastructure.controller.ProductApiPaths.BASE_PRODUCT_PATH;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import({
        SecurityConfig.class,
        GlobalExceptionHandler.class
})
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /* 🔒 DEPENDENCIA DEL FILTRO */
    @MockitoBean
    private JwtService jwtService;

    /* 🧠 CASO DE USO */
    @MockitoBean
    private CreateProductUseCase createProductUseCase;

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_create_product_and_return_201() throws Exception {

        when(createProductUseCase.execute(any(), any(), anyInt()))
                .thenReturn("product-id-1");

        mockMvc.perform(post(BASE_PRODUCT_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CreateProductRequest("Laptop", new BigDecimal("1500.00"), 10)
                        )))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("product-id-1"));
    }

    @Test
    void should_return_401_when_not_authenticated() throws Exception {
        mockMvc.perform(post(BASE_PRODUCT_PATH))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "USER")
    void should_return_403_when_not_admin() throws Exception {
        mockMvc.perform(post(BASE_PRODUCT_PATH))
                .andExpect(status().isForbidden());
    }
}
