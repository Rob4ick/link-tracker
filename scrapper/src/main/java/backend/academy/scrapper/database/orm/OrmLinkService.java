package backend.academy.scrapper.database.orm;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.InvalidLinkException;
import backend.academy.exceptions.LinkNotFoundException;
import backend.academy.exceptions.SubscriptionAlreadyExistException;
import backend.academy.scrapper.client.ResourceData;
import backend.academy.scrapper.database.LinkService;
import backend.academy.scrapper.database.orm.entity.Link;
import backend.academy.scrapper.database.orm.entity.Subscription;
import backend.academy.scrapper.database.orm.entity.User;
import backend.academy.scrapper.service.UrlService;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrmLinkService implements LinkService {
    private final UrlService urlService;
    private final UserRepository userRepository;
    private final LinkRepository linkRepository;
    private final SubscriptionRepository subscriptionRepository;

    @Transactional
    public void delete(Long tgChatId, RemoveLinkRequest link) {
        if (!subscriptionRepository.existsByUser_TgIdAndLink_Url(tgChatId, link.link())) {
            throw new LinkNotFoundException(link.link(), tgChatId);
        }
        subscriptionRepository.deleteByUser_TgIdAndLink_Url(tgChatId, link.link());
    }

    @Transactional(readOnly = true)
    public List<LinkResponse> getLinks(Long tgChatId) {
        return subscriptionRepository.findByUser_TgId(tgChatId).stream()
                .map(subscription -> {
                    Link link = subscription.link();
                    return new LinkResponse(link.id(), link.url(), subscription.tags(), subscription.filters());
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public LinkResponse save(Long tgChatId, AddLinkRequest addLinkRequest) {
        ResourceData data = urlService.startProcessing(addLinkRequest.link());

        if (data == null) {
            throw new InvalidLinkException();
        }

        User user = userRepository.findByTgId(tgChatId).orElseGet(() -> userRepository.save(new User(null, tgChatId)));

        Link link = linkRepository
                .findByUrl(addLinkRequest.link())
                .orElseGet(() -> linkRepository.save(new Link(
                    null, addLinkRequest.link(),
                    data.createdAt() != null ? data.createdAt() : ZonedDateTime.now())));

        if (!subscriptionRepository.existsByUser_TgIdAndLink_Url(tgChatId, addLinkRequest.link())) {
            subscriptionRepository.save(
                    new Subscription(null, user, link, addLinkRequest.tags(), addLinkRequest.filters()));
        } else {
            throw new SubscriptionAlreadyExistException();
        }

        return new LinkResponse(link.id(), link.url(), null, null);
    }
}
