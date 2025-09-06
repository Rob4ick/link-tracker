package backend.academy.bot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import backend.academy.bot.models.Link;
import backend.academy.dto.AddLinkRequest;
import com.pengrad.telegrambot.request.SendMessage;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class TrackCommandTests extends BaseTest {
    @Test
    void execute_shouldAddLinkTrackingSuccessfully() {
        Long chatId = 1L;
        Link link = new Link("https://example.com", List.of("java"), List.of());

        trackCommand.execute(chatId, telegramBot, botClient, link);

        verify(botClient, times(1)).addLinkTracking(eq(chatId), any(AddLinkRequest.class));
        ArgumentCaptor<SendMessage> captor = ArgumentCaptor.forClass(SendMessage.class);
        verify(telegramBot).execute(captor.capture());

        String messageText = (String) captor.getValue().getParameters().get("text");
        assertThat(messageText).isEqualTo("Ссылка успешно добавлена");
    }
}
