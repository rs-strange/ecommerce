package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.jwt.JwtAuthenticationFilter;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.products.application.*;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductDeletedException;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import com.villenetsystem.ecommerce_backend.products.infrastructure.config.MethodSecurityConfig;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.UpdateProductRequest;
import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.villenetsystem.ecommerce_backend.products.infrastructure.controller.ProductApiPaths.BASE_PRODUCT_PATH;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
public class DeleteProductControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @Autowired
    private ObjectMapper objectMapper;

    /* 🔐 SEGURIDAD */
    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private GetProductsUseCase getProductsUseCase;

    @MockitoBean
    private CreateProductUseCase createProductUseCase;


    @MockitoBean
    private GetProductByIdUseCase getProductByIdUseCase;

    @MockitoBean
    private UpdateProductUseCase updateProductUseCase;

    @MockitoBean
    private DeleteProductUseCase deleteProductService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_delete_product_and_return_204() throws Exception {
        doNothing().when(deleteProductService).execute("1");

        mockMvc.perform(delete(BASE_PRODUCT_PATH.concat("/1")))
                .andExpect(status().isNoContent());

        verify(deleteProductService).execute("1");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_return_404_when_product_not_found() throws Exception {
        doThrow(new ProductNotFoundException("99"))
                .when(deleteProductService).execute("99");

        mockMvc.perform(delete(BASE_PRODUCT_PATH.concat("/99")))
                .andExpect(status().isNotFound());

    }

    @Test
    @WithMockUser(roles = "USER")
    void should_return_403_when_not_admin() throws Exception {
        mockMvc.perform(delete(BASE_PRODUCT_PATH.concat("/1")))
                .andExpect(status().isForbidden());
    }

    @Test
    void should_return_403_when_not_authenticated() throws Exception {
        mockMvc.perform(delete(BASE_PRODUCT_PATH.concat("/1")))
                .andExpect(status().isForbidden());
    }

    @Test
    void should_return_401_when_token_is_invalid() throws Exception {

        when(jwtService.parseToken(anyString()))
                .thenThrow(new JwtException("Invalid token"));

        mockMvc.perform(delete(BASE_PRODUCT_PATH.concat("/1"))
                .header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void should_return_404_when_product_is_deleted() throws Exception {

        when(getProductByIdUseCase.execute("1"))
                .thenThrow(new ProductDeletedException("1"));

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("PRODUCT_NOT_FOUND"));
    }

    @Test
    void should_return_only_visible_products() throws Exception {

        Product product = Product.from(
                UUID.fromString("1"), "Laptop", BigDecimal.TEN, 5, ProductStatus.ACTIVE, Instant.now()
        );

        when(getProductsUseCase.execute())
                .thenReturn(List.of(product));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Laptop"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_return_404_when_updating_deleted_product() throws Exception {

        UpdateProductRequest updateRequest =
                new UpdateProductRequest(
                        "Laptop Pro",
                        new BigDecimal("1800.00"),
                        5,
                        ProductStatus.ACTIVE
                );

        doThrow(new ProductDeletedException("1"))
                .when(updateProductUseCase)
                .execute(any(), any(), any(), anyInt(), any());

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isNotFound());
    }


}
