package backend.academy.scrapper.repository.inMemory;

import backend.academy.dto.LinkResponse;
import backend.academy.scrapper.repository.LinksRepository;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import org.springframework.stereotype.Repository;

@Getter
@Repository
public class InMemoryLinks implements LinksRepository {
    private final HashMap<String, Set<Long>> links;
    private final HashMap<String, ZonedDateTime> lastUpdate;

    public InMemoryLinks() {
        links = new HashMap<>();
        lastUpdate = new HashMap<>();
    }

    @Override
    public void addLink(LinkResponse link) {
        Set<Long> numbersSet = links.computeIfAbsent(link.url(), k -> new HashSet<>());

        numbersSet.add(link.id());
        lastUpdate.put(link.url(), ZonedDateTime.now());
    }

    @Override
    public boolean deleteLink(Long id, String link) {
        return links.get(link).remove(id);
    }
}
