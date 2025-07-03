package backend.academy.scrapper.client.handlers;

import backend.academy.exceptions.NoAccessException;
import backend.academy.scrapper.ScrapperConfig;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.stackOverflow.StackOverflowResponse;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class StackOverflowHandler extends AbstractUrlHandler {
    private final WebClient webClient;
    private final String URI = "/{id}?y=&site=stackoverflow";

    public StackOverflowHandler(WebClient.Builder webClientBuilder, ScrapperConfig scrapperConfig) {
        super("^https://stackoverflow\\.com/questions/(\\d+)(/.*)?$");
        this.webClient = webClientBuilder
                .baseUrl(scrapperConfig.stackOverflow().apiUrl())
                .build();
    }

    @Override
    public ResourceData handle(String url) {
        if (parse(url)) {
            long questionId = Long.parseLong(url.split("/")[4]);

            ResponseEntity<StackOverflowResponse> response = webClient
                    .get()
                    .uri(URI, questionId)
                    .retrieve()
                    .toEntity(StackOverflowResponse.class)
                    .block();

            if (response.getBody() != null && response.getStatusCode().is2xxSuccessful()) {
                return null;

                //                    new ResourceData(
                //                        response.getBody().items().getFirst().getCreationDate(),
                //                        response.getBody().items().getLast().getLastEditDate());
            }
            throw new HttpClientErrorException(response.getStatusCode());
        }
        return passToNextHandler(url);
    }

    @Override
    public boolean isRepoAvailable(String url) {
        if (parse(url)) {
            long questionId = Long.parseLong(url.split("/")[4]);
            webClient
                    .get()
                    .uri(URI, questionId)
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
}
