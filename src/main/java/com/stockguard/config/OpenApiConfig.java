package com.stockguard.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI stockGuardOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Stock-Guard API")
                .version("v1")
                .description("Smart Supply Chain Fraud & Inventory Intelligence Platform"));
    }
}
