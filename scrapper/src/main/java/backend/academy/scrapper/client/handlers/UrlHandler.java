package backend.academy.scrapper.client.handlers;

import backend.academy.scrapper.client.ResourceData;

public interface UrlHandler {
    void setNext(UrlHandler next);

    ResourceData handle(String url);

    boolean parse(String url);

    boolean isRepoAvailable(String url);
}
