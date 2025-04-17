package backend.academy.scrapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import backend.academy.dto.AddLinkRequest;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.scrapper.repository.LinksRepository;
import backend.academy.scrapper.repository.SubscriptionRepository;
import backend.academy.scrapper.repository.inMemory.InMemoryLinks;
import backend.academy.scrapper.repository.inMemory.InMemorySubscription;
import java.util.List;
import backend.academy.scrapper.service.LinkService;
import backend.academy.scrapper.service.UrlService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LinkServiceTest {

    private LinkService linkService;
    private UrlService urlService;
    private LinksRepository linksRepository;
    private SubscriptionRepository subscriptionRepository;

    @BeforeEach
    void setUp() {
        urlService = mock(UrlService.class);
        linksRepository = new InMemoryLinks();
        subscriptionRepository = new InMemorySubscription();
        linkService = new LinkService(linksRepository, subscriptionRepository, urlService);
    }

    @Test
    @DisplayName("Добавление ссылки")
    void test1() {
        Long userId = 1L;
        String url = "https://example.com/repo";
        List<String> tags = List.of("github");
        List<String> filters = List.of("stars");

        AddLinkRequest request = new AddLinkRequest(url, tags, filters);

        when(urlService.startParsing(url)).thenReturn(true);

        LinkResponse response = linkService.save(userId, request);

        assertNotNull(response);
        assertEquals(url, response.url());
        assertEquals(tags, response.tags());
        assertEquals(filters, response.filters());

        List<LinkResponse> userLinks = linkService.getLinks(userId);
        assertEquals(1, userLinks.size());
        assertEquals(url, userLinks.get(0).url());
    }

    @Test
    @DisplayName("Удаление ссылки")
    void test2() {
        Long userId = 1L;
        String url = "https://example.com/delete";

        when(urlService.startParsing(url)).thenReturn(true);

        AddLinkRequest request = new AddLinkRequest(url, List.of(), List.of());
        LinkResponse saved = linkService.save(userId, request);
        assertNotNull(saved);

        List<LinkResponse> linksBeforeDelete = linkService.getLinks(userId);
        assertEquals(1, linksBeforeDelete.size());

        linkService.delete(userId, new RemoveLinkRequest(url));

        List<LinkResponse> linksAfterDelete = linkService.getLinks(userId);
        assertTrue(linksAfterDelete.isEmpty());
    }
}
