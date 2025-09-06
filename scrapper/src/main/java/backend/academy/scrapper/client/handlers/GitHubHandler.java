package backend.academy.scrapper.client.handlers;

import backend.academy.exceptions.NoAccessException;
import backend.academy.scrapper.ScrapperConfig;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.gitHub.GitHubResponse;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
public class GitHubHandler extends AbstractUrlHandler {
    private final ScrapperConfig config;
    private final WebClient webClient;

    public GitHubHandler(WebClient.Builder builder, ScrapperConfig config) {
        super("^(https?://)?(www\\.)?github\\.com/[a-zA-Z0-9_-]+/[a-zA-Z0-9_-]+/?$");
        this.config = config;
        this.webClient = builder.build();
    }

    @Override
    public ResourceData handle(String url) {
        if (parse(url)) {
            ResponseEntity<List<GitHubResponse>> response = webClient
                    .get()
                    .uri(convertToApiUrl(url))
                    .header(
                            HttpHeaders.AUTHORIZATION,
                            "Bearer " + config.gitHub().accessToken())
                    .retrieve()
                    .toEntity(new ParameterizedTypeReference<List<GitHubResponse>>() {})
                    .block();

            if (response != null && response.getStatusCode().is2xxSuccessful()) {
                if (response.getBody().isEmpty()) {
                    return new ResourceData(null, null, null, null);
                }
                return new ResourceData(
                    response.getBody().getFirst().title(),
                    response.getBody().getFirst().user().login(),
                    response.getBody().getFirst().createdAt(),
                    response.getBody()
                        .getFirst()
                        .body()
//                        .codePoints()
//                        .limit(200)
//                        .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
//                        .toString()
                );
            }
            throw new HttpClientErrorException(
                    response != null
                            ? response.getStatusCode()
                            : org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return passToNextHandler(url);
    }

    @Override
    public boolean isRepoAvailable(String url) {
        if (parse(url)) {
            webClient
                    .get()
                    .uri(convertToApiUrl(url))
                    .header(
                            HttpHeaders.AUTHORIZATION,
                            "Bearer " + config.gitHub().accessToken())
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, response -> {
                        throw new NoAccessException();
                    })
                    .bodyToMono(Void.class)
                    .block();
            return true;
        }
        return passToNextParser(url);
    }

    private String convertToApiUrl(String url) {
        return url.replace("https://github.com/", config.gitHub().apiUrl()) + "/issues";
    }
}
