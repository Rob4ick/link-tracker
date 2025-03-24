package backend.academy.scrapper.repository.inMemory;

import backend.academy.dto.LinkResponse;
import backend.academy.scrapper.repository.SubscriptionRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemorySubscription implements SubscriptionRepository {
    private final Map<Long, List<LinkResponse>> subscriptions;

    public InMemorySubscription() {
        subscriptions = new ConcurrentHashMap<>();
    }

    @Override
    public List<LinkResponse> getLinks(Long id) {
        if (subscriptions.containsKey(id)) {
            return subscriptions.get(id);
        }
        List<LinkResponse> links = new ArrayList<>();
        return links;
    }

    @Override
    public void delete(Long id, String link) {
        List<LinkResponse> linkResponses = subscriptions.get(id);

        linkResponses.removeIf(linkResponse -> linkResponse.url().equals(link));
    }

    @Override
    public void save(LinkResponse link) {
        List<LinkResponse> linkResponses = subscriptions.computeIfAbsent(link.id(), k -> new ArrayList<>());

        linkResponses.add(link);
    }
}
