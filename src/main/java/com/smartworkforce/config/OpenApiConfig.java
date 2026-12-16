package com.smartworkforce.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI smartWorkforceOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Smart Workforce API")
                .description("Керування персоналом і графіками змін")
                .version("v1"));
    }
}
