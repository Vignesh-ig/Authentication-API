package com.api.auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("JWT Authentication API")
                        .version("1.0.0")
                        .description("JWT Authentication API")
                        .contact(new Contact()
                                .name("Vignesh")
                                .email("vs696422@gmail.com")
                        )
                );
    }
}
