package co.com.crediya.autenticacion.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI documentacion() {
        return new OpenAPI().info(new Info()
                .title("CrediYa - Autenticacion")
                .version("1.0.0")
                .description("Microservicio para el registro y gestion de usuarios"));
    }
}
