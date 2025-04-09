package backend.academy.scrapper.repository.inMemory;

import backend.academy.scrapper.model.Link;
import backend.academy.scrapper.repository.LinksRepository;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.Getter;
import org.springframework.stereotype.Repository;

@Getter
@Repository
public class InMemoryLinks implements LinksRepository {
    private final Set<Link> links;
    private final ConcurrentMap<String, ZonedDateTime> lastUpdate;

    public InMemoryLinks() {
        links = Collections.synchronizedSet(new HashSet<>());
        lastUpdate = new ConcurrentHashMap<>();
    }

    @Override
    public void save(Link link) {
        links.add(link);
        lastUpdate.put(link.url(), ZonedDateTime.now());
    }

    @Override
    public boolean delete(long id) {
        return links.removeIf(link -> link.id() == id);
    }
}
