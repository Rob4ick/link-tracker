package backend.academy.scrapper;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.LinkNotFoundException;
import backend.academy.scrapper.repository.LinksRepository;
import backend.academy.scrapper.repository.SubscriptionRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LinkService {
    private final LinksRepository linksRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final UrlService urlService;

    public void delete(Long id, RemoveLinkRequest link) {
        try {
            linksRepository.delete(id, link.link());
            subscriptionRepository.delete(id, link.link());
        } catch (NullPointerException e) {
            throw new LinkNotFoundException();
        }
    }

    public List<LinkResponse> getLinks(Long id) {
        return subscriptionRepository.getLinks(id);
    }

    public LinkResponse save(Long id, AddLinkRequest addLinkRequest) {
        if (urlService.startParsing(addLinkRequest.link())) {
            LinkResponse newLink =
                    new LinkResponse(id, addLinkRequest.link(), addLinkRequest.tags(), addLinkRequest.filters());

            linksRepository.save(newLink);
            subscriptionRepository.save(newLink);

            return newLink;
        }
        return null;
    }
}
