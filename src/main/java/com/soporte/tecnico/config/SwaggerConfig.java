package com.soporte.tecnico.config;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Indica que esta clase contiene beans de configuración
public class SwaggerConfig {

    // Bean que configura la información mostrada en Swagger UI
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(
                new Info()
                    .title("API - Soporte Técnico")
                    .description("Documentación de la API para gestionar solicitudes de soporte técnico")
                    .version("1.0.0")
            );
    }
}
