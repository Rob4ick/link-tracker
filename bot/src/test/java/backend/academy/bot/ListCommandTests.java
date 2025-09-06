package backend.academy.bot;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import com.pengrad.telegrambot.request.SendMessage;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

public class ListCommandTests extends BaseTest {
    private final Long chatId = 12345L;

    @Test
    @DisplayName("Пользователь ничего не отслеживает")
    void test1() {
        when(botClient.getAllLinks(chatId)).thenReturn(new ListLinksResponse(List.of(), 0));

        listCommand.execute(chatId, telegramBot, botClient, null);

        ArgumentCaptor<SendMessage> messageCaptor = ArgumentCaptor.forClass(SendMessage.class);
        verify(telegramBot).execute(messageCaptor.capture());

        SendMessage sentMessage = messageCaptor.getValue();
        Assertions.assertEquals(chatId, sentMessage.getParameters().get("chat_id"));
        Assertions.assertEquals(
                "Вы пока ничего не отслеживаете(", sentMessage.getParameters().get("text"));
    }

    @Test
    @DisplayName("Пользователь отслеживает несколько ссылок")
    void test2() {
        ListLinksResponse response = new ListLinksResponse(
                List.of(
                        new LinkResponse(1L, "https://example.com", null, null),
                        new LinkResponse(2L, "https://github.com", null, null)),
                2);
        when(botClient.getAllLinks(chatId)).thenReturn(response);

        listCommand.execute(chatId, telegramBot, botClient, null);

        ArgumentCaptor<SendMessage> sendMessageCaptor = ArgumentCaptor.forClass(SendMessage.class);
        verify(telegramBot).execute(sendMessageCaptor.capture());

        SendMessage sentMessage = sendMessageCaptor.getValue();
        Assertions.assertEquals(
                "https://example.com\n" + "  Тегов нет\n"
                        + "  Фильтров нет\n"
                        + "https://github.com\n"
                        + "  Тегов нет\n"
                        + "  Фильтров нет\n",
                sentMessage.getParameters().get("text"));
    }
}
