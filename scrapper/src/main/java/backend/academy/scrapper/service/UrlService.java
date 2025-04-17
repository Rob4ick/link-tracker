package backend.academy.scrapper.service;

import backend.academy.scrapper.client.handlers.UrlHandler;
import backend.academy.scrapper.client.ResourceData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlHandler handler;

    public ResourceData startProcessing(String url) {
        return handler.handle(url);
    }

    public boolean startParsing(String url) {
        return handler.isRepoAvailable(url);
    }
}
