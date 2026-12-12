package com.planificador.tareas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Qué páginas pueden llamar a la API. Se controla con la propiedad app.cors.allowed-origins
// (en Render: variable CORS_ORIGINS con las direcciones separadas por coma).
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${app.cors.allowed-origins:*}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .maxAge(3600); // el navegador recuerda el permiso 1 hora y evita repetir la consulta previa (OPTIONS)
    }
}