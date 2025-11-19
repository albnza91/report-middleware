package com.gg.middleware.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Generador de Reportes API")
                        .version("v1")
                        .description("API para generar/imprimir reportes de trasacciones del negocio.")
                        .contact(new Contact().name("Generador Reportes").email("garage.guru.adm@gmail.com")))
                .servers(List.of(
                        new Server().url("http://localhost:9898/garage-guru/api/v1").description("Local")
                ));
    }
}
