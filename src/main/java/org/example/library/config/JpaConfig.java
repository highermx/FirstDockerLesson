package org.example.library.config;

import org.hibernate.validator.constraints.UUID;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

@Configuration
@EnableJpaAuditing
public class JpaConfig {
    @Bean
    public AuditorAware<UUID> auditorAware() {
        return () -> Optional.of(UUID.randomUUID()); // Реализация для аудита
    }
}
