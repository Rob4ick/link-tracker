package backend.academy.scrapper;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.scrapper.client.gitHub.GitHubClient;
import backend.academy.scrapper.client.stackOverflow.StackOverflowClient;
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
    private final GitHubClient gitHubClient;
    private final StackOverflowClient stackOverflowClient;

    public void deleteLink(Long id, RemoveLinkRequest link) {
        try {
            linksRepository.deleteLink(id, link.link());
            subscriptionRepository.deleteLink(id, link.link());
        } catch (NullPointerException e) {
            throw new NullPointerException("Ссылка не найдена");
        }
    }

    public List<LinkResponse> getLinks(Long id) {
        return subscriptionRepository.getLinks(id);
    }

    public LinkResponse postLink(Long id, AddLinkRequest addLinkRequest) {
        if (gitHubClient.isRepoAvailable(addLinkRequest.link())
                || stackOverflowClient.isRepoAvailable(addLinkRequest.link())) {
            gitHubClient.isRepoAvailable(addLinkRequest.link());
            LinkResponse newLink =
                    new LinkResponse(id, addLinkRequest.link(), addLinkRequest.tags(), addLinkRequest.filters());

            subscriptionRepository.postLink(newLink);
            linksRepository.addLink(newLink);

            return newLink;
        } else {
            throw new NullPointerException("Некорректная ссылка");
        }
    }
}
