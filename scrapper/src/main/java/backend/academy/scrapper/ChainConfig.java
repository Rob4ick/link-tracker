package backend.academy.scrapper;

import backend.academy.scrapper.client.handlers.HandlerChain;
import backend.academy.scrapper.client.handlers.UrlHandler;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChainConfig {
    @Bean
    public HandlerChain requestHandler(List<UrlHandler> handlers) {
        return new HandlerChain(handlers);
    }
}
