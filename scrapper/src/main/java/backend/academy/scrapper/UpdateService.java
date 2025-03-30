package backend.academy.scrapper;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.ScrapperClient;
import backend.academy.scrapper.repository.LinksRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateService {
    private final LinksRepository linksRepository;
    private final ScrapperClient client;
    private final UrlService urlService;

    public void checkAllSubscriptions() {
        linksRepository.links().keySet().forEach(this::updateSubscription);
    }

    public void updateSubscription(String url) {
        ResourceData resourceData = urlService.startProcessing(url);

        if (resourceData != null) {
            if (resourceData
                    .lastUpdateTime()
                    .isAfter(linksRepository.lastUpdate().get(url))) {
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
}
