package com.villenetsystem.ecommerce_backend.products.infrastructure.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@TestConfiguration
@EnableMethodSecurity(prePostEnabled = true)
public class MethodSecurityConfig {
}

