package backend.academy.scrapper.repository.inMemory;

import backend.academy.scrapper.model.Link;
import backend.academy.scrapper.model.Subscription;
import backend.academy.scrapper.repository.SubscriptionRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class InMemorySubscription implements SubscriptionRepository {
    private final List<Subscription> subscriptions;

    public InMemorySubscription() {
        subscriptions = Collections.synchronizedList(new ArrayList<>());
    }

    @Override
    public List<Link> getLinks(long id) {
        synchronized (subscriptions) {
            return subscriptions.stream()
                    .filter(subscription -> subscription.user().id() == id)
                    .map(Subscription::link)
                    .collect(Collectors.toList());
        }
    }

    @Override
    public boolean delete(long id, String url) {
        return subscriptions.removeIf(subscription ->
                subscription.user().id() == id && subscription.link().url().equals(url));
    }

    @Override
    public void save(Subscription subscription) {
        subscriptions.add(subscription);
    }

    @Override
    public List<Long> getUserIdsByUrl(String url) {
        synchronized (subscriptions) {
            return subscriptions.stream()
                    .filter(subscription -> subscription.link().url().equals(url))
                    .map(subscription -> subscription.user().id())
                    .collect(Collectors.toList());
        }
    }
}
