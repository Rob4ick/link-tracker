package backend.academy.scrapper;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.ScrapperClient;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.gitHub.GitHubClient;
import backend.academy.scrapper.client.stackOverflow.StackOverflowClient;
import backend.academy.scrapper.repository.LinksRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateService {
    private final GitHubClient gitHubClient;
    private final StackOverflowClient stackOverflowClient;
    private final LinksRepository linksRepository;
    private final ScrapperClient client;

    public void updateAllSubscribes() {
        linksRepository.links().keySet().forEach(this::updateSubscription);
    }

    public void updateSubscription(String url) {
        ResourceData resourceData;

        if (gitHubClient.parse(url)) {
            resourceData = gitHubClient.findData(url);
        } else if (stackOverflowClient.parse(url)) {
            resourceData = stackOverflowClient.findData(url);
        } else {
            return;
        }

        if (resourceData.lastUpdateTime().isAfter(linksRepository.lastUpdate().get(url))) {
            linksRepository.lastUpdate().put(url, resourceData.lastUpdateTime());

            linksRepository.links().get(url).forEach(link -> {
                client.sendUpdate(new LinkUpdate(
                        1L,
                        url,
                        "Обновление по вашей ссылке",
                        linksRepository.links().get(url).stream().toList()));
            });
        }
    }
}
