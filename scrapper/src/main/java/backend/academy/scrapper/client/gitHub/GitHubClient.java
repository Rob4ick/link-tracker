package backend.academy.scrapper.client.gitHub;

import backend.academy.scrapper.ScrapperConfig;
import backend.academy.scrapper.client.ResourceData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class GitHubClient {
    private final ScrapperConfig config;
    private static final String baseUrl = "https://api.github.com/repos/";
    private final String regex = "^(https?://)?(www\\.)?github\\.com/[a-zA-Z0-9_-]+/[a-zA-Z0-9_-]+/?$";
    private final Pattern pattern = Pattern.compile(regex);
    private WebClient webClient;

    public ResourceData findData(String url) {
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
        throw new HttpClientErrorException(response.getStatusCode());
    }

    public boolean parse(String url) {
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
    }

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
        return false;
    }

    private String convertToApiUrl(String url) {
        return url.replace("https://github.com/", baseUrl);
    }
}
