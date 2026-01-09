package com.villenetsystem.ecommerce_backend.auth.infrastructure.security;

import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.jwt.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.villenetsystem.ecommerce_backend.auth.infrastructure.controller.AuthApiPaths.BASE_AUTH_PATH;
import static com.villenetsystem.ecommerce_backend.products.infrastructure.controller.ProductApiPaths.BASE_PRODUCT_PATH;
import static com.villenetsystem.ecommerce_backend.users.infrastructure.controller.UserApiPaths.BASE_USER_PATH;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        /* 🔓 PUBLICOS */
                        .requestMatchers(HttpMethod.POST, BASE_USER_PATH + "/**").permitAll()
                        .requestMatchers(BASE_AUTH_PATH.concat("/**")).permitAll()

                        /* 🟢 PRODUCTS */
                        /* 🔓 PUBLICOS */
                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()

                        /* 🔐 PROTEGIDOS */
                        .requestMatchers(HttpMethod.POST, "/api/products").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/products/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")


                        /* 🔐 PROTEGIDOS */
                        .requestMatchers(HttpMethod.GET, BASE_USER_PATH.concat("/me")).authenticated()
                        .requestMatchers(HttpMethod.GET, BASE_USER_PATH.concat("/**")).authenticated()
                        .requestMatchers(HttpMethod.DELETE, BASE_USER_PATH.concat("/**")).hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, BASE_PRODUCT_PATH).hasRole("ADMIN")

                        /* 🚫 TODO LO DEMAS */
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
