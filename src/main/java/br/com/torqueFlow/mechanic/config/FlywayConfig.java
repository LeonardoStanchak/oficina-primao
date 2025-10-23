package br.com.torqueFlow.mechanic.config;

import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class FlywayConfig {

    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy() {
        return flyway -> {
            log.info("🚀 Executando migrações Flyway...");
            flyway.repair();
            flyway.migrate();
            log.info("✅ Migrações aplicadas com sucesso (versão atual: {})", flyway.info().current().getVersion());
        };
    }
}
