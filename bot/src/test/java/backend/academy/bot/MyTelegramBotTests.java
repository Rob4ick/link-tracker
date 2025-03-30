// package backend.academy.bot;
//
// import static org.junit.Assert.assertEquals;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;
//
// import backend.academy.bot.client.BotClient;
// import backend.academy.bot.config.BotConfig;
// import backend.academy.bot.telegram.MyTelegramBot;
// import com.pengrad.telegrambot.TelegramBot;
// import com.pengrad.telegrambot.UpdatesListener;
// import com.pengrad.telegrambot.model.Chat;
// import com.pengrad.telegrambot.model.Message;
// import com.pengrad.telegrambot.model.Update;
// import com.pengrad.telegrambot.request.SendMessage;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.mockito.ArgumentCaptor;
// import org.mockito.Mockito;
// import org.mockito.junit.jupiter.MockitoExtension;
//
// @ExtendWith(MockitoExtension.class)
// public class MyTelegramBotTests {
//    private MyTelegramBot myTelegramBot;
//    private TelegramBot botMock;
//    private Update updateMock;
//    private Message messageMock;
//    private Chat chatMock;
//    private BotClient httpClientMock;
//
//    @BeforeEach
//    void setUp() {
//        botMock = Mockito.mock(TelegramBot.class);
//        httpClientMock = Mockito.mock(BotClient.class);
//
//        Mockito.doNothing().when(botMock).setUpdatesListener(Mockito.any(UpdatesListener.class));
//
//        updateMock = Mockito.mock(Update.class);
//        messageMock = Mockito.mock(Message.class);
//        chatMock = Mockito.mock(Chat.class);
//
//        when(updateMock.message()).thenReturn(messageMock);
//        when(messageMock.chat()).thenReturn(chatMock);
//        when(chatMock.id()).thenReturn(12345L);
//
//        myTelegramBot = new MyTelegramBot(new BotConfig("dummy_token"));
//        myTelegramBot.bot(botMock);
//        myTelegramBot.client(httpClientMock);
//        myTelegramBot.init();
//    }
//
//    @Test
//    @DisplayName("Ввод неправильной команды")
//    void test1() {
//
//        when(messageMock.text()).thenReturn("/unknown_command");
//        myTelegramBot.handleMessage(updateMock);
//
//        ArgumentCaptor<SendMessage> sendMessageCaptor = ArgumentCaptor.forClass(SendMessage.class);
//        verify(botMock).execute(sendMessageCaptor.capture());
//
//        SendMessage sentMessage = sendMessageCaptor.getValue();
//        assertEquals(12345L, sentMessage.getParameters().get("chat_id"));
//        assertEquals("Команда не найдена", sentMessage.getParameters().get("text"));
//    }
//
//    @Test
//    @DisplayName("Ввод правильной команды /start")
//    void test2() {
//        when(messageMock.text()).thenReturn("/start");
//        Mockito.doNothing().when(httpClientMock).userRegistration(Mockito.anyLong());
//
//        myTelegramBot.handleMessage(updateMock);
//
//        ArgumentCaptor<SendMessage> sendMessageCaptor = ArgumentCaptor.forClass(SendMessage.class);
//        verify(botMock).execute(sendMessageCaptor.capture());
//
//        SendMessage sentMessage = sendMessageCaptor.getValue();
//
//        assertEquals(12345L, sentMessage.getParameters().get("chat_id"));
//        assertEquals(
//                "Привет, это бот для отслеживания ссылок. Вы успешно зарегистрированы. Для справки по командам введите
// /help",
//                sentMessage.getParameters().get("text"));
//    }
// }
