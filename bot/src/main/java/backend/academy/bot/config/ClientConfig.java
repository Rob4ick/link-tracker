package backend.academy.bot.config;

import backend.academy.bot.client.BotClient;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;

@ConfigurationProperties(prefix = "bot-client", ignoreUnknownFields = false)
public record ClientConfig(String baseUrl) {
    @Bean
    public BotClient botClient() {
        return new BotClient(ClientConfig.this);
    }
}
