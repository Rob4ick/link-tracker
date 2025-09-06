package backend.academy.bot.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "bot-client", ignoreUnknownFields = false)
public record ClientConfig(String baseUrl) {}
