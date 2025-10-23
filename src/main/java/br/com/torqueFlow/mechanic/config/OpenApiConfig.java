package br.com.torqueFlow.mechanic.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI torqueFlowOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TorqueFlow Mechanic API")
                        .version("1.0.0")
                        .description("API para orquestração de processos Camunda BPM para tuning e modificação veicular"));
    }
}
