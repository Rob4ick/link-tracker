package backend.academy.bot.client;

import backend.academy.bot.config.ClientConfig;
import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.ApiErrorResponse;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BotClient {
    private final WebClient webClient;

    private final String URL = "/tg-chat/{id}";
    private final String LINKS = "/links";
    private final String HEADER = "Tg-Chat-Id";

    @Autowired
    public BotClient(ClientConfig clientConfig) {
        this.webClient = WebClient.builder().baseUrl(clientConfig.baseUrl()).build();
    }

    public void userRegistration(long id) {
        webClient
                .post()
                .uri(URL, id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(Void.class)
                .block();
    }

    public void deleteUser(long id) {
        webClient
                .delete()
                .uri(URL, id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(Void.class)
                .block();
    }

    public ListLinksResponse getAllLinks(Long tgChatId) {
        return webClient
                .get()
                .uri(LINKS)
                .header(HEADER, String.valueOf(tgChatId))
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(ListLinksResponse.class)
                .block();
    }

    public LinkResponse addLinkTracking(Long tgChatId, AddLinkRequest addLinkRequest) {
        return webClient
                .method(HttpMethod.POST)
                .uri(LINKS)
                .header(HEADER, String.valueOf(tgChatId))
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(addLinkRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(LinkResponse.class)
                .block();
    }

    public LinkResponse removeLink(Long tgChatId, RemoveLinkRequest link) {
        return webClient
                .method(HttpMethod.DELETE)
                .uri(LINKS)
                .header(HEADER, String.valueOf(tgChatId))
                .bodyValue(link)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(LinkResponse.class)
                .block();
    }
}
