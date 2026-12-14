package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.products.application.*;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.*;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
public class GetProductByIdControllerTest {

    @Autowired
    private MockMvc mockMvc;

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
    void should_return_product_when_exists() throws Exception {

        Product product = Product.from(UUID.fromString("1"), "Teclado", BigDecimal.valueOf(250.00), 55, ProductStatus.ACTIVE, Instant.now());

        when(getProductByIdUseCase.execute("1"))
                .thenReturn(product);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Teclado"));
    }

    @Test
    void should_return_404_when_not_found() throws Exception {

        when(getProductByIdUseCase.execute("99"))
                .thenThrow(new ProductNotFoundException("99"));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound());
    }
}
