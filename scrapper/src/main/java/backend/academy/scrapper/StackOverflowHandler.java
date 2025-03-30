package backend.academy.scrapper;

import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.stackOverflow.StackOverflowResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Order(1)
public class StackOverflowHandler extends AbstractUrlHandler {
    private static final String STACK_OVERFLOW_API_URL = "https://api.stackexchange.com/2.3/questions";
    private final String regex = "^https://stackoverflow\\.com/questions/(\\d+)(/.*)?$";
    private final Pattern pattern = Pattern.compile(regex);
    private final WebClient webClient;

    public StackOverflowHandler(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(STACK_OVERFLOW_API_URL).build();
    }

    @Override
    public ResourceData handle(String url) {
        if (parse(url)) {
            long questionId = Long.parseLong(url.split("/")[4]);

            ResponseEntity<StackOverflowResponse> response = webClient
                    .get()
                    .uri("/{id}?y=&site=stackoverflow", questionId)
                    .retrieve()
                    .toEntity(StackOverflowResponse.class)
                    .block();

            if (response.getBody() != null && response.getStatusCode().is2xxSuccessful()) {
                return ResourceData.builder()
                        .createTime(response.getBody().items().getFirst().getCreationDate())
                        .lastUpdateTime(response.getBody().items().getLast().getLastEditDate())
                        .build();
            }
            throw new HttpClientErrorException(response.getStatusCode());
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
            long questionId = Long.parseLong(url.split("/")[4]);
            webClient
                    .get()
                    .uri("/{id}?y=&site=stackoverflow", questionId)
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
}
