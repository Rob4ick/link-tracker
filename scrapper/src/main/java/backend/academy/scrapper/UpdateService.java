package backend.academy.scrapper;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.ScrapperClient;
import backend.academy.scrapper.model.Link;
import backend.academy.scrapper.repository.LinksRepository;
import backend.academy.scrapper.repository.SubscriptionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateService {
    private final LinksRepository linksRepository;
    private final ScrapperClient client;
    private final UrlService urlService;
    private final SubscriptionRepository subscriptionRepository;

    public void checkAllSubscriptions() {
        linksRepository.links().forEach(this::updateSubscription);
    }

    public void updateSubscription(Link link) {
        String url = link.url();
        ResourceData resourceData = urlService.startProcessing(url);

        if (resourceData != null) {
            if (resourceData
                    .lastUpdateTime()
                    .isAfter(linksRepository.lastUpdate().get(url))) {
                linksRepository.lastUpdate().put(url, resourceData.lastUpdateTime());

                client.sendUpdate(new LinkUpdate(
                        link.id(), url, "Обновление по вашей ссылке", subscriptionRepository.getUserIdsByUrl(url)));
            }
        }
    }
}
