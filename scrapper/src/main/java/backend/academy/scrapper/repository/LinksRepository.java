package backend.academy.scrapper.repository;

import backend.academy.dto.LinkResponse;
import org.springframework.stereotype.Repository;

@Repository
public interface LinksRepository {
    public void addLink(LinkResponse link);

    public boolean deleteLink(Long id, String link);
}
