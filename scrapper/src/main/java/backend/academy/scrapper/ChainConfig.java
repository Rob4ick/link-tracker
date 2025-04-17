package backend.academy.scrapper;

import backend.academy.scrapper.client.handlers.UrlHandler;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ChainConfig {
    @Bean
    @Primary
    public UrlHandler requestHandler(List<UrlHandler> handlers) {
        for (int i = 0; i < handlers.size() - 1; i++) {
            handlers.get(i).setNext(handlers.get(i + 1));
        }

        return handlers.getFirst();
    }
}
