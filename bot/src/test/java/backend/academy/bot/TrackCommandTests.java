// package backend.academy.bot;
//
// import static org.junit.Assert.assertEquals;
// import static org.junit.Assert.assertThrows;
// import static org.mockito.ArgumentMatchers.eq;
// import static org.mockito.Mockito.mock;
// import static org.mockito.Mockito.verify;
//
// import backend.academy.bot.client.BotClient;
// import backend.academy.bot.models.Link;
// import backend.academy.bot.telegram.commands.TrackCommand;
// import backend.academy.dto.AddLinkRequest;
// import com.pengrad.telegrambot.TelegramBot;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.mockito.ArgumentCaptor;
// import java.util.Collections;
//
// public class TrackCommandTests {
//    private TrackCommand trackCommand;
//    private TelegramBot bot;
//    private BotClient httpClient;
//    private Long chatId;
//
//    @BeforeEach
//    void setUp() {
//        trackCommand = new TrackCommand();
//        bot = mock(TelegramBot.class);
//        httpClient = mock(BotClient.class);
//        chatId = 12345L;
//    }
//
//    @Test
//    @DisplayName("Корректная ссылка на гитхаб")
//    void test1() {
//        Link link = new Link(Collections.emptyList(), Collections.emptyList());
//        link.url("https://github.com/example/repo");
//
//        trackCommand.execute(chatId, bot, httpClient, link);
//
//        ArgumentCaptor<AddLinkRequest> requestCaptor = ArgumentCaptor.forClass(AddLinkRequest.class);
//        verify(httpClient).addLinkTracking(eq(chatId), requestCaptor.capture());
//        assertEquals("https://github.com/example/repo", requestCaptor.getValue().link());
//    }
//
//    @Test
//    @DisplayName("Корректная ссылка на стековерфлоу")
//    void test2() {
//        Link link = new Link(Collections.emptyList(), Collections.emptyList());
//        link.url("https://stackoverflow.com/questions/12345/example");
//
//        trackCommand.execute(chatId, bot, httpClient, link);
//
//        ArgumentCaptor<AddLinkRequest> requestCaptor = ArgumentCaptor.forClass(AddLinkRequest.class);
//        verify(httpClient).addLinkTracking(eq(chatId), requestCaptor.capture());
//        assertEquals(
//                "https://stackoverflow.com/questions/12345/example",
//                requestCaptor.getValue().link());
//    }
//
//    @Test
//    @DisplayName("Некорректная ссылка")
//    void test3() {
//        Link link = new Link(Collections.emptyList(), Collections.emptyList());
//        link.url("https://example.com");
//
//        Exception exception = assertThrows(
//                NullPointerException.class, () -> new AddLinkRequest(link.url(), link.tags(), link.filters()));
//        assertEquals(
//                "Некорректная ссылка. Пока поддерживаются только ссылки на GitHub или StackOverflow",
//                exception.getMessage());
//    }
// }
