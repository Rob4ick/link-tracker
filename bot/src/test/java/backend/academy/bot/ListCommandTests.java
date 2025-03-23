package backend.academy.bot;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.telegram.commands.ListCommand;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

public class ListCommandTests {
    private TelegramBot botMock;
    private BotClient httpClientMock;
    private ListCommand listCommand;
    private final Long chatId = 12345L;

    @BeforeEach
    void setUp() {
        botMock = mock(TelegramBot.class);
        httpClientMock = mock(BotClient.class);
        listCommand = new ListCommand();
    }

    @Test
    @DisplayName("Пользователь ничего не отслеживает")
    void testListCommandWithNoLinks() {
        when(httpClientMock.getAllLinks(chatId)).thenReturn(new ListLinksResponse(List.of(), 0));

        listCommand.execute(chatId, botMock, httpClientMock, null);

        ArgumentCaptor<SendMessage> sendMessageCaptor = ArgumentCaptor.forClass(SendMessage.class);
        verify(botMock).execute(sendMessageCaptor.capture());

        SendMessage sentMessage = sendMessageCaptor.getValue();
        assertEquals(
                "Вы пока ничего не отслеживаете(", sentMessage.getParameters().get("text"));
    }

    @Test
    @DisplayName("Пользователь отслеживает несколько ссылок")
    void testListCommandWithLinks() {
        ListLinksResponse response = new ListLinksResponse(
                List.of(
                        new LinkResponse(1L, "https://example.com", null, null),
                        new LinkResponse(2L, "https://github.com", null, null)),
                2);
        when(httpClientMock.getAllLinks(chatId)).thenReturn(response);

        listCommand.execute(chatId, botMock, httpClientMock, null);

        ArgumentCaptor<SendMessage> sendMessageCaptor = ArgumentCaptor.forClass(SendMessage.class);
        verify(botMock).execute(sendMessageCaptor.capture());

        SendMessage sentMessage = sendMessageCaptor.getValue();
        assertEquals(
                "https://example.com\n" + "  Тегов нет\n"
                        + "  Фильтров нет\n"
                        + "https://github.com\n"
                        + "  Тегов нет\n"
                        + "  Фильтров нет\n",
                sentMessage.getParameters().get("text"));
    }
}
