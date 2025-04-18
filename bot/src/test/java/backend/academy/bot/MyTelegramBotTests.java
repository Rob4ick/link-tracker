package backend.academy.bot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import backend.academy.bot.telegram.commands.Command;
import backend.academy.bot.telegram.commands.TrackCommand;
import com.pengrad.telegrambot.model.Chat;
import com.pengrad.telegrambot.model.Message;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class MyTelegramBotTests extends BaseTest {
    @Test
    @DisplayName("Неизвестная команда")
    void test1() {
        long chatId = 123L;
        Update update = mockUpdate(chatId, "/unknown");

        when(commandManager.commands()).thenReturn(new ConcurrentHashMap<>(Map.of()));

        myTelegramBot.handleMessage(update);

        ArgumentCaptor<SendMessage> captor = ArgumentCaptor.forClass(SendMessage.class);
        verify(telegramBot).execute(captor.capture());

        SendMessage sentMessage = captor.getValue();
        assertThat(sentMessage.getParameters().get("chat_id")).isEqualTo(chatId);
        assertThat(sentMessage.getParameters().get("text")).isEqualTo("Команда не найдена");
    }

    @Test
    @DisplayName("Команда /track")
    void test2() {
        long chatId = 456L;
        Update update = mockUpdate(chatId, "/track");

        Command trackCommand = new TrackCommand();

        ConcurrentMap<String, Command> mockMap = new ConcurrentHashMap<>();
        mockMap.put("/track", trackCommand);
        when(commandManager.commands()).thenReturn(mockMap);

        myTelegramBot.handleMessage(update);

        ArgumentCaptor<SendMessage> captor = ArgumentCaptor.forClass(SendMessage.class);
        verify(telegramBot).execute(captor.capture());

        SendMessage sentMessage = captor.getValue();
        assertThat(sentMessage.getParameters().get("chat_id")).isEqualTo(chatId);
        assertThat(sentMessage.getParameters().get("text")).isEqualTo("Введите URL:");
    }

    private Update mockUpdate(long chatId, String text) {
        Update update = mock(Update.class);
        Message message = mock(Message.class);
        Chat chat = mock(Chat.class);

        when(update.message()).thenReturn(message);
        when(message.chat()).thenReturn(chat);
        when(message.text()).thenReturn(text);
        when(chat.id()).thenReturn(chatId);

        return update;
    }
}
