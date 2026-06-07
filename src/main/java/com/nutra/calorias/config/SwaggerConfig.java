package com.nutra.calorias.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Calories API")
                        .description("API para controle de calorias e refeições")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Matheus")
                                .email("matheus@email.com")));
    }
}