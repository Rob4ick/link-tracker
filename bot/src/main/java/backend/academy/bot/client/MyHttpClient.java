package backend.academy.bot.client;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.ApiErrorResponse;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.ApiException;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class MyHttpClient {
    private final WebClient webClient;

    public MyHttpClient() {
        this.webClient = WebClient.builder().baseUrl("http://localhost:8081").build();
    }

    public void userRegistration(long id) {
        webClient
                .post()
                .uri("/tg-chat/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(Void.class)
                .block();
    }

    public void deleteUser(long id) {
        webClient
                .delete()
                .uri("/tg-chat/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(Void.class)
                .block();
    }

    public ListLinksResponse getAllLinks(Long tgChatId) {
        return webClient
                .get()
                .uri("/links")
                .header("Tg-Chat-Id", String.valueOf(tgChatId))
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(ListLinksResponse.class)
                .block();
    }

    public LinkResponse addLinkTracking(Long tgChatId, AddLinkRequest addLinkRequest) {
        return webClient
                .method(HttpMethod.POST)
                .uri("/links")
                .header("Tg-Chat-Id", String.valueOf(tgChatId))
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
                .uri("/links")
                .header("Tg-Chat-Id", String.valueOf(tgChatId))
                .bodyValue(link)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> response.bodyToMono(ApiErrorResponse.class)
                        .flatMap(error -> Mono.error(new ApiException(error))))
                .bodyToMono(LinkResponse.class)
                .block();
    }
}
