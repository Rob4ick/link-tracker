package backend.academy.scrapper.database;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import java.util.List;

public interface LinkService {
    void delete(Long tgChatId, RemoveLinkRequest link);

    List<LinkResponse> getLinks(Long tgChatId);

    LinkResponse save(Long tgChatId, AddLinkRequest addLinkRequest);
}
