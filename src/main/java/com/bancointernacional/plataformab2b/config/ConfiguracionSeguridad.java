package com.bancointernacional.plataformab2b.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ConfiguracionSeguridad {
    @Bean
    SecurityFilterChain configurarSeguridad(HttpSecurity http) throws Exception {
        // SOLO para desarrollo local. Reemplazar antes de cualquier despliegue.
        return http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(autorizacion -> autorizacion.anyRequest().permitAll())
                .build();
    }
}
