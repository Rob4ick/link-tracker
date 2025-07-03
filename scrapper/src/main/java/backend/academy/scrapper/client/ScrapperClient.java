package backend.academy.scrapper.client;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.config.ClientConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@Slf4j
public class ScrapperClient implements UpdateSender {
    private final WebClient webClient;

    public ScrapperClient(ClientConfig clientConfig, WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(clientConfig.baseUrl()).build();
    }

    public void sendUpdate(LinkUpdate linkUpdate) {
        log.atInfo().log("Sending update link " + linkUpdate);
        webClient
                .method(HttpMethod.POST)
                .bodyValue(linkUpdate)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
}
