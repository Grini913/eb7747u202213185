package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.interfaces.rest.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ColdChain Storage API")
                        .description("REST API for cold room management and storage bookings")
                        .version("1.0.0"));
    }
}
