package backend.academy.bot.telegram;

import backend.academy.bot.ChatState;
import backend.academy.bot.client.BotClient;
import backend.academy.bot.models.Link;
import backend.academy.bot.telegram.commands.Command;
import backend.academy.bot.telegram.commands.TrackCommand;
import backend.academy.bot.telegram.commands.UntrackCommand;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.BotCommand;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.request.SetMyCommands;
import jakarta.annotation.PostConstruct;
import java.util.Collections;
import java.util.HashMap;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientRequestException;

@Slf4j
@Component
@RequiredArgsConstructor
public class MyTelegramBot {
    private final TelegramBot bot;
    private final CommandManager manager;
    private final BotClient client;

    private final HashMap<Long, ChatState> chatStates = new HashMap<>();
    private final HashMap<Long, Link> urls = new HashMap<>();

    @PostConstruct
    public void init() {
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

        log.info("Получено сообщение: {} от {}", text, chatId);

        ChatState currentState = chatStates.getOrDefault(chatId, ChatState.DEFAULT);

        if (currentState == ChatState.DEFAULT) {
            String[] args = text.split(" ");
            Command command = manager.commands().get(args[0]);

            if (command == null) {
                log.info("Команда не найдена: {}", text);
                log.info("id: {}", chatId);
                bot.execute(new SendMessage(chatId, "Команда не найдена"));
            } else {
                if (command instanceof TrackCommand) {

                    chatStates.put(chatId, ChatState.TRACK_AWAITING_URL);
                    urls.put(chatId, new Link(Collections.emptyList(), Collections.emptyList()));
                    bot.execute(new SendMessage(chatId, "Введите URL:"));

                } else if (command instanceof UntrackCommand) {

                    chatStates.put(chatId, ChatState.UNTRACK_AWAITING_URL);
                    urls.put(chatId, new Link(Collections.emptyList(), Collections.emptyList()));
                    bot.execute(new SendMessage(chatId, "Введите URL"));

                } else {
                    command.execute(chatId, bot, client, null);
                }
            }
        } else if (currentState == ChatState.TRACK_AWAITING_URL) {

            chatStates.put(chatId, ChatState.AWAITING_TAGS);
            urls.get(chatId).url(text);
            bot.execute(new SendMessage(chatId, "URL получен. Теперь введите теги:"));

        } else if (currentState == ChatState.AWAITING_TAGS) {

            chatStates.put(chatId, ChatState.AWAITING_FILTERS);
//            urls.get(chatId).tags(List.of(text.split(" ")));
            bot.execute(new SendMessage(chatId, "Теги получены. Теперь введите фильтры:"));

        } else if (currentState == ChatState.AWAITING_FILTERS) {

            chatStates.put(chatId, ChatState.DEFAULT);
//            urls.get(chatId).filters(List.of(text.split(" ")));
            Command command = new TrackCommand();
            command.execute(chatId, bot, client, urls.get(chatId));

        } else if (currentState == ChatState.UNTRACK_AWAITING_URL) {

            chatStates.put(chatId, ChatState.DEFAULT);
            urls.get(chatId).url(text);
            Command command = new UntrackCommand();
            command.execute(chatId, bot, client, urls.get(chatId));
        }
    }
}
