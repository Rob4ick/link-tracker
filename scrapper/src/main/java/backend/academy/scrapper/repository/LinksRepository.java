package backend.academy.scrapper.repository;

import backend.academy.dto.LinkResponse;
import java.time.ZonedDateTime;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public interface LinksRepository {
    public Map<String, Set<Long>> links();

    public void addLink(LinkResponse link);

    public boolean deleteLink(Long id, String link);

    public Map<String, ZonedDateTime> lastUpdate();
}
