package backend.academy.scrapper.service;

import backend.academy.scrapper.client.handlers.HandlerChain;
import backend.academy.scrapper.client.ResourceData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final HandlerChain chainHandler;

    public ResourceData startProcessing(String url) {
        return chainHandler.firstHandler().handle(url);
    }

    public boolean startParsing(String url) {
        return chainHandler.firstHandler().isRepoAvailable(url);
    }
}
