package backend.academy.scrapper.database.orm;

import backend.academy.dto.LinkUpdate;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.client.UpdateSender;
import backend.academy.scrapper.database.UpdateService;
import backend.academy.scrapper.database.orm.entity.Link;
import backend.academy.scrapper.service.UrlService;
import jakarta.transaction.Transactional;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrmUpdateService implements UpdateService {
    private final SubscriptionRepository subscriptionRepository;
    private final LinkRepository linkRepository;
    private final UrlService urlService;
    private final UpdateSender updateSender;

    @Value("${update-service.batch-size}")
    private int pageSize;

    @Override
    @Transactional
    public void checkAllSubscriptions() {
        ZonedDateTime threshold = ZonedDateTime.now().minusHours(24);
        int page = 0;
        Page<Link> linkPage;

        do {
            linkPage = linkRepository.findByLastUpdateBefore(threshold, PageRequest.of(page, pageSize));

            for (Link link : linkPage.getContent()) {
                processLink(link);
            }

            page++;
        } while (linkPage.hasNext());
    }

    private void processLink(Link link) {
        ResourceData data = urlService.startProcessing(link.url());

        log.info("Проверка ссылки: {}", link.url());

        if (data.createdAt().isAfter(link.lastUpdate())) {
            link.lastUpdate(data.createdAt());
            linkRepository.save(link);

            List<Long> users = subscriptionRepository.findTgIdsByUrl(link.id());

            String message = String.format(
                    """
                    🔔 *Обновление по вашей подписке!*

                    %s
                    Название: %s
                    Автор: `%s`
                    Создано: %s

                    📝 Описание:
                    > %s
                    """,
                    link.url(),
                    data.title(),
                    data.userName(),
                    data.createdAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                data.body().length() > 200 ? data.body().substring(0, 200) + "..." : data.body());

            LinkUpdate update = new LinkUpdate(link.id(), link.url(), message, users);

            updateSender.sendUpdate(update);
        }
    }
}
