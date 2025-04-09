package backend.academy.scrapper.repository;

import backend.academy.scrapper.model.Link;
import java.time.ZonedDateTime;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public interface LinksRepository {
    Set<Link> links();

    void save(Link link);

    boolean delete(long id);

    ConcurrentMap<String, ZonedDateTime> lastUpdate();
}
