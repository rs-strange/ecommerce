package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.SecurityConfig;
import com.villenetsystem.ecommerce_backend.common.web.GlobalExceptionHandler;
import com.villenetsystem.ecommerce_backend.products.application.CreateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.application.GetProductByIdUseCase;
import com.villenetsystem.ecommerce_backend.products.application.GetProductsUseCase;
import com.villenetsystem.ecommerce_backend.products.application.UpdateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ProductController.class)
@Import({
        SecurityConfig.class,
        GlobalExceptionHandler.class
})
class GetProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /* 🔐 SEGURIDAD */
    @MockitoBean
    private JwtService jwtService;

    /* 🧠 CASOS DE USO */
    @MockitoBean
    private CreateProductUseCase createProductUseCase;

    @MockitoBean
    private GetProductsUseCase getProductsUseCase;

    @MockitoBean
    private GetProductByIdUseCase getProductByIdUseCase;

    @MockitoBean
    private UpdateProductUseCase updateProductUseCase;

    @Test
    void should_return_200_and_list_of_products() throws Exception {

        when(getProductsUseCase.execute()).thenReturn(
                List.of(
                        Product.create("Laptop", BigDecimal.valueOf(12000.00), 1),
                        Product.create("Mouse", BigDecimal.valueOf(125.00), 10)
                )
        );

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Laptop"));
    }
}
