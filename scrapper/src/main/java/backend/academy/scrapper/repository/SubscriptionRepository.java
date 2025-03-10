package backend.academy.scrapper.repository;

import backend.academy.dto.LinkResponse;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository {
    public List<LinkResponse> getLinks(Long id);

    public void deleteLink(Long id, String link);

    public void postLink(LinkResponse link);
}
