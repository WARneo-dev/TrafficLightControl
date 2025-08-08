package com.example.traffic.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info().title("Traffic Light Control API").version("1.0")
                .description("API for managing traffic lights (AUTO/MANUAL) and live updates via WebSocket"));
    }
}
