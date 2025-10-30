package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Configuración de la seguridad sin autenticación
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()  // Permitir acceso a la consola de H2 sin autenticación
                        .anyRequest().permitAll()  // Permitir acceso sin autenticación a todas las rutas
                )
                .csrf(csrf -> csrf.disable())  // Deshabilitar CSRF de forma moderna
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));  // Permitir que H2 cargue en un iframe

        return http.build();
    }
}
