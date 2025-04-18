package backend.academy.bot;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.telegram.CommandManager;
import backend.academy.bot.telegram.MyTelegramBot;
import backend.academy.bot.telegram.commands.ListCommand;
import backend.academy.bot.telegram.commands.TrackCommand;
import com.pengrad.telegrambot.TelegramBot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest(properties = "spring.profiles.active=test")
public abstract class BaseTest {

    @MockBean
    protected TelegramBot telegramBot;

    @MockBean
    protected BotClient botClient;

    @Autowired
    protected MyTelegramBot myTelegramBot;

    @MockBean
    protected CommandManager commandManager;

    @Autowired
    protected TrackCommand trackCommand;

    @Autowired
    protected ListCommand listCommand;
}
