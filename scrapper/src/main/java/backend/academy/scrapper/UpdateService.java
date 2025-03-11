package backend.academy.scrapper;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.MyHttpClient;
import backend.academy.scrapper.client.gitHub.GitHubClient;
import backend.academy.scrapper.repository.LinksRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateService {
    private final GitHubClient gitHubClient;
    private final LinksRepository linksRepository;
    private final MyHttpClient client;

    public void updateAllSubscribes() {
        linksRepository.links().keySet().forEach(this::updateSubscription);
    }

    public void updateSubscription(String url) {
        var resourceData = gitHubClient.findData(url);
        if (resourceData.lastUpdateTime().isAfter(linksRepository.lastUpdate().get(url))) {
            linksRepository.lastUpdate().put(url, resourceData.lastUpdateTime());
            if (gitHubClient.parse(url)) {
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
}
