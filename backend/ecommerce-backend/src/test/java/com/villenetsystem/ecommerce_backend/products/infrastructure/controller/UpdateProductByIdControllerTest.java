package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.products.application.CreateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.application.GetProductByIdUseCase;
import com.villenetsystem.ecommerce_backend.products.application.GetProductsUseCase;
import com.villenetsystem.ecommerce_backend.products.application.UpdateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.UpdateProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doNothing;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
public class UpdateProductByIdControllerTest {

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
    UpdateProductUseCase updateProductUseCase;

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_update_product_and_return_200() throws Exception {

        UpdateProductRequest request =
                new UpdateProductRequest(
                        "Laptop Pro",
                        new BigDecimal("1800.00"),
                        5,
                        ProductStatus.ACTIVE
                );

        doNothing().when(updateProductUseCase)
                .execute(any(), any(), any(), anyInt(), any());

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void should_return_403_when_not_admin() throws Exception {

        mockMvc.perform(put("/api/products/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    void should_return_401_when_not_authenticated() throws Exception {

        mockMvc.perform(put("/api/products/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void should_return_404_when_product_not_found() throws Exception {

        UpdateProductRequest request = new UpdateProductRequest(
                "Laptop",
                new BigDecimal("1500.00"),
                10,
                ProductStatus.ACTIVE
        );

        doThrow(new ProductNotFoundException("99"))
                .when(updateProductUseCase)
                .execute(any(), any(), any(), anyInt(), any());

        mockMvc.perform(put("/api/products/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());

    }

}
