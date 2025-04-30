package backend.academy.scrapper.client.handlers;

import lombok.Getter;
import java.util.List;

@Getter
public class HandlerChain {
    private final UrlHandler firstHandler;

    public HandlerChain(List<UrlHandler> handlers) {
        for (int i = 0; i < handlers.size() - 1; i++) {
            handlers.get(i).setNext(handlers.get(i + 1));
        }
        this.firstHandler = handlers.getFirst();
    }
}
