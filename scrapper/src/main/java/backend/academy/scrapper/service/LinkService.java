package backend.academy.scrapper.service;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.InvalidLinkException;
import backend.academy.exceptions.LinkNotFoundException;
import backend.academy.scrapper.model.Link;
import backend.academy.scrapper.model.Subscription;
import backend.academy.scrapper.model.User;
import backend.academy.scrapper.repository.LinksRepository;
import backend.academy.scrapper.repository.SubscriptionRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LinkService {
    private final LinksRepository linksRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final UrlService urlService;

    public void delete(Long id, RemoveLinkRequest link) {
        if (!subscriptionRepository.delete(id, link.link())) {
            throw new LinkNotFoundException(link.link(), id);
        }
    }

    public List<LinkResponse> getLinks(Long id) {
        return subscriptionRepository.getLinks(id).stream()
                .map(link -> new LinkResponse(link.id(), link.url(), link.tags(), link.filters()))
                .collect(Collectors.toList());
    }

    public LinkResponse save(Long id, AddLinkRequest addLinkRequest) {
        if (urlService.startParsing(addLinkRequest.link())) {
            Link newLink = new Link(id, addLinkRequest.link(), addLinkRequest.tags(), addLinkRequest.filters());

            linksRepository.save(newLink);
            subscriptionRepository.save(new Subscription(new User(id), newLink));

            return new LinkResponse(newLink.id(), newLink.url(), newLink.tags(), newLink.filters());
        }
        throw new InvalidLinkException();
    }
}
