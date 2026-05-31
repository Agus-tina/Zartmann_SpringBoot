package com.example.Zartmann_SpringBoot.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI zartmannOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Zartmann REST API")
                        .description("Documentacion de los endpoints REST del sistema Zartmann.")
                        .version("1.0.0"));
    }
}
