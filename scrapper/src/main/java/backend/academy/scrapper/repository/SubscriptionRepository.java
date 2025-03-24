package backend.academy.scrapper.repository;

import backend.academy.dto.LinkResponse;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository {
    public List<LinkResponse> getLinks(Long id);

    public void delete(Long id, String link);

    public void save(LinkResponse link);
}
