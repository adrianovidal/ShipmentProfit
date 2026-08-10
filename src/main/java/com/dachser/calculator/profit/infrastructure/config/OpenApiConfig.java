package com.dachser.calculator.profit.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI dachserOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Dachser Shipment Profit API")
                .version("1.0.0")
                .description("API for calculating shipment profit and loss."));
    }
}
