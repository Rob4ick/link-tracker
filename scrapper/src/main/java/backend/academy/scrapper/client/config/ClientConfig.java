package backend.academy.scrapper.client.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "scrapper-client", ignoreUnknownFields = false)
public record ClientConfig(String baseUrl) {}
