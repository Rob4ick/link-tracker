package backend.academy.scrapper.client;

import backend.academy.dto.LinkUpdate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@AllArgsConstructor
@Slf4j
public class MyHttpClient {
    private static final String BASE_URL = "http://localhost:8080/updates";
    private final WebClient webClient;

    public boolean sendUpdate(LinkUpdate linkUpdate) {
        log.atInfo().log("Sending update link " + linkUpdate);
        webClient
                .method(HttpMethod.POST)
                .uri(BASE_URL)
                .bodyValue(linkUpdate)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
        return true;
    }
}
