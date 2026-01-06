package com.example.EduTech.OpenAPIConfig;

import io.swagger.v3.oas.models.info.Info;//Despliega la informacion ej nombre, version
import io.swagger.v3.oas.models.OpenAPI;//Permite generar la interaccion con las APIS
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI edutechOpenAPI(){

        return new OpenAPI()
        .info(new Info()
        .title("API - Gestion de cursos")
        .description("Microservicios de API REST para gestionar catalogo de cursos, usuario, carrito,notificaciones y reporte ")
        .version("v2.0")
        );

    }
}
