package backend.academy.scrapper;

import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.gitHub.GitHubResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Order(2)
@RequiredArgsConstructor
public class GitHubHandler extends AbstractUrlHandler {
    private final ScrapperConfig config;
    private static final String baseUrl = "https://api.github.com/repos/";
    private final String regex = "^(https?://)?(www\\.)?github\\.com/[a-zA-Z0-9_-]+/[a-zA-Z0-9_-]+/?$";
    private final Pattern pattern = Pattern.compile(regex);
    private WebClient webClient;

    @Override
    public ResourceData handle(String url) {
        ResponseEntity<GitHubResponse> response = webClient
                .get()
                .uri(convertToApiUrl(url))
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + config.githubToken())
                .retrieve()
                .toEntity(GitHubResponse.class)
                .block();
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return ResourceData.builder()
                    .createTime(response.getBody().created_at())
                    .lastUpdateTime(response.getBody().updated_at())
                    .build();
        }
        return passToNextHandler(url);
    }

    @Override
    public boolean parse(String url) {
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
    }

    @Override
    public boolean isRepoAvailable(String url) {
        if (parse(url)) {
            webClient
                    .get()
                    .uri(convertToApiUrl(url))
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + config.githubToken())
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, response -> {
                        throw new NullPointerException("Нет доступа или несуществующая ссылка(");
                    })
                    .bodyToMono(Void.class)
                    .block();
            return true;
        }
        return passToNextParser(url);
    }

    private String convertToApiUrl(String url) {
        return url.replace("https://github.com/", baseUrl);
    }
}
