package com.tecsup.gestionpedidos.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .userDetailsService(userDetailsService)

                .authorizeHttpRequests(auth -> auth

                        // GET -> USER y ADMIN
                        .requestMatchers(HttpMethod.GET,
                                "/clientes/**",
                                "/categorias/**",
                                "/productos/**",
                                "/pedidos/**")
                        .hasAnyRole("USER", "ADMIN")

                        // POST -> ADMIN
                        .requestMatchers(HttpMethod.POST,
                                "/clientes/**",
                                "/categorias/**",
                                "/productos/**",
                                "/pedidos/**")
                        .hasRole("ADMIN")

                        // PUT -> ADMIN
                        .requestMatchers(HttpMethod.PUT,
                                "/clientes/**",
                                "/categorias/**",
                                "/productos/**")
                        .hasRole("ADMIN")

                        // DELETE -> ADMIN
                        .requestMatchers(HttpMethod.DELETE,
                                "/clientes/**",
                                "/categorias/**",
                                "/productos/**",
                                "/pedidos/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
