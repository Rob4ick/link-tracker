package backend.academy.scrapper.repository;

import backend.academy.scrapper.model.Link;
import backend.academy.scrapper.model.Subscription;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository {
    List<Link> getLinks(long id);

    boolean delete(long id, String url);

    void save(Subscription subscription);

    List<Long> getUserIdsByUrl(String url);
}
