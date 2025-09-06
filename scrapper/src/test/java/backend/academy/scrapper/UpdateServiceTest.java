// package backend.academy.scrapper;
//
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.mockito.Mockito.any;
// import static org.mockito.Mockito.mock;
// import static org.mockito.Mockito.never;
// import static org.mockito.Mockito.times;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;
//
// import backend.academy.dto.LinkUpdate;
// import backend.academy.scrapper.client.ResourceData;
// import backend.academy.scrapper.client.ScrapperClient;
// import backend.academy.scrapper.model.Link;
// import backend.academy.scrapper.service.UpdateService;
// import backend.academy.scrapper.service.UrlService;
// import java.time.ZonedDateTime;
// import java.util.List;
// import java.util.Set;
// import java.util.concurrent.ConcurrentHashMap;
// import java.util.concurrent.ConcurrentMap;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.mockito.ArgumentCaptor;
//
// class UpdateServiceTest {
//
//    private LinksRepository linksRepository;
//    private ScrapperClient scrapperClient;
//    private UrlService urlService;
//    private SubscriptionRepository subscriptionRepository;
//    private UpdateService updateService;
//
//    @BeforeEach
//    void setUp() {
//        linksRepository = mock(LinksRepository.class);
//        scrapperClient = mock(ScrapperClient.class);
//        urlService = mock(UrlService.class);
//        subscriptionRepository = mock(SubscriptionRepository.class);
//
//        updateService = new UpdateService(linksRepository, scrapperClient, urlService, subscriptionRepository);
//    }
//
//    @Test
//    @DisplayName("Проверка отправления обновления по ссылку")
//    void test1() {
//        Link link = new Link(1L, "https://example.com", List.of(), List.of());
//
//        when(linksRepository.links()).thenReturn(Set.of(link));
//
//        ZonedDateTime oldTime = ZonedDateTime.now().minusDays(1);
//        ZonedDateTime newTime = ZonedDateTime.now();
//
//        ConcurrentMap<String, ZonedDateTime> lastUpdateMap = new ConcurrentHashMap<>();
//        lastUpdateMap.put(link.url(), oldTime);
//        when(linksRepository.lastUpdate()).thenReturn(lastUpdateMap);
//
//        when(urlService.startProcessing(link.url())).thenReturn(new ResourceData(newTime, ZonedDateTime.now()));
//
//        List<Long> subscribedUsers = List.of(100L, 200L);
//        when(subscriptionRepository.getUserIdsByUrl(link.url())).thenReturn(subscribedUsers);
//
//        updateService.checkAllSubscriptions();
//
//        ArgumentCaptor<LinkUpdate> captor = ArgumentCaptor.forClass(LinkUpdate.class);
//        verify(scrapperClient, times(1)).sendUpdate(captor.capture());
//
//        LinkUpdate update = captor.getValue();
//        assertEquals(link.id(), update.id());
//        assertEquals(link.url(), update.url());
//        assertEquals("Обновление по вашей ссылке", update.description());
//        assertEquals(subscribedUsers, update.tgChatIds());
//    }
//
//    @Test
//    @DisplayName("Пользователю не отправляется обновление")
//    void test2() {
//        Link link = new Link(1L, "https://example.com", List.of(), List.of());
//
//        ZonedDateTime sameTime = ZonedDateTime.now();
//        when(linksRepository.links()).thenReturn(Set.of(link));
//
//        ConcurrentMap<String, ZonedDateTime> lastUpdateMap = new ConcurrentHashMap<>();
//        lastUpdateMap.put(link.url(), sameTime);
//        when(linksRepository.lastUpdate()).thenReturn(lastUpdateMap);
//
//        when(urlService.startProcessing(link.url())).thenReturn(new ResourceData(sameTime, sameTime));
//
//        updateService.checkAllSubscriptions();
//
//        verify(scrapperClient, never()).sendUpdate(any());
//    }
// }
