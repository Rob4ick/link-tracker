package backend.academy.bot.telegram;

import backend.academy.bot.ChatState;
import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.config.BotConfig;
import backend.academy.bot.models.Link;
import backend.academy.bot.telegram.commands.Command;
import backend.academy.bot.telegram.commands.HelpCommand;
import backend.academy.bot.telegram.commands.ListCommand;
import backend.academy.bot.telegram.commands.StartCommand;
import backend.academy.bot.telegram.commands.TrackCommand;
import backend.academy.bot.telegram.commands.UntrackCommand;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.BotCommand;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.request.SetMyCommands;
import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientRequestException;

@Slf4j
@Component
@RequiredArgsConstructor
public class MyTelegramBot {
    private final BotConfig botConfig;
    @Setter
    private TelegramBot bot;
    @Getter
    private CommandManager manager;
    @Setter
    private MyHttpClient httpClient = new MyHttpClient();
    private final HashMap<Long, ChatState> chatStates = new HashMap<>();
    private final HashMap<Long, Link> urls = new HashMap<>();

    private static final Logger logger = LoggerFactory.getLogger(MyTelegramBot.class);

    @PostConstruct
    public void init() {
        if (this.bot == null) {
            logger.info("Запуск Telegram-бота...");
            this.bot = new TelegramBot(botConfig.telegramToken());
        }

        this.manager = new CommandManager();

        manager.addCommand(new HelpCommand(manager));
        manager.addCommand(new StartCommand());
        manager.addCommand(new ListCommand());
        manager.addCommand(new TrackCommand());
        manager.addCommand(new UntrackCommand());

        BotCommand[] botCommands = ListBotCommand.getCommandList(manager);
        SetMyCommands setMyCommands = new SetMyCommands(botCommands);
        bot.execute(setMyCommands);

        bot.setUpdatesListener(updates -> {
            for (Update update : updates) {
                try {
                    handleMessage(update);
                } catch (WebClientRequestException e) {
                    long chatId = update.message().chat().id();
                    bot.execute(new SendMessage(chatId, "Сервер сейчас недоступен, попробуйте чуть позже"));
                }
            }
            return UpdatesListener.CONFIRMED_UPDATES_ALL;
        });
    }

    public void handleMessage(@NotNull Update update) {
        long chatId = update.message().chat().id();
        String text = update.message().text();

        logger.info("Получено сообщение: {} от {}", text, chatId);

        ChatState currentState = chatStates.getOrDefault(chatId, ChatState.DEFAULT);

        if (currentState == ChatState.DEFAULT) {
            String[] args = text.split(" ");
            Command command = manager.commands().get(args[0]);

            if (command == null) {
                logger.info("Команда не найдена: {}", text);
                logger.info("id: {}", chatId);
                bot.execute(new SendMessage(chatId, "Команда не найдена"));
            } else {
                if (command instanceof TrackCommand) {

                    chatStates.put(chatId, ChatState.TRACK_AWAITING_URL);
                    urls.put(chatId, new Link());
                    bot.execute(new SendMessage(chatId, "Введите URL:"));

                } else if (command instanceof UntrackCommand) {

                    chatStates.put(chatId, ChatState.UNTRACK_AWAITING_URL);
                    urls.put(chatId, new Link());
                    bot.execute(new SendMessage(chatId, "Введите URL"));

                } else {
                    command.execute(chatId, bot, httpClient, null);
                }
            }
        } else if (currentState == ChatState.TRACK_AWAITING_URL) {

            chatStates.put(chatId, ChatState.AWAITING_TAGS);
            urls.get(chatId).url(text);
            bot.execute(new SendMessage(chatId, "URL получен. Теперь введите теги:"));

        } else if (currentState == ChatState.AWAITING_TAGS) {

            chatStates.put(chatId, ChatState.AWAITING_FILTERS);
            urls.get(chatId).tags(List.of(text.split(" ")));
            bot.execute(new SendMessage(chatId, "Теги получены. Теперь введите фильтры:"));

        } else if (currentState == ChatState.AWAITING_FILTERS) {

            chatStates.put(chatId, ChatState.DEFAULT);
            urls.get(chatId).filters(List.of(text.split(" ")));
            Command command = new TrackCommand();
            command.execute(chatId, bot, httpClient, urls.get(chatId));

        } else if (currentState == ChatState.UNTRACK_AWAITING_URL) {

            chatStates.put(chatId, ChatState.DEFAULT);
            urls.get(chatId).url(text);
            Command command = new UntrackCommand();
            command.execute(chatId, bot, httpClient, urls.get(chatId));

        }
    }
}
