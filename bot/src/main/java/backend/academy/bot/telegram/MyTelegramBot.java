package backend.academy.bot.telegram;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.config.BotConfig;
import backend.academy.bot.telegram.commands.Command;
import backend.academy.bot.telegram.commands.HelpCommand;
import backend.academy.bot.telegram.commands.ListCommand;
import backend.academy.bot.telegram.commands.StartCommand;
import backend.academy.bot.telegram.commands.TrackCommand;
import backend.academy.bot.telegram.commands.UntrackCommand;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MyTelegramBot {
    private final BotConfig botConfig;
    private TelegramBot bot;
    private CommandManager manager;


    @PostConstruct
    public void init() {
        log.info("Запуск Telegram-бота...");
        this.bot = new TelegramBot(botConfig.telegramToken());
        this.manager = new CommandManager();

        manager.addCommand(new HelpCommand(manager));
        manager.addCommand(new StartCommand());
        manager.addCommand(new ListCommand());
        manager.addCommand(new TrackCommand());
        manager.addCommand(new UntrackCommand());

        bot.setUpdatesListener(updates -> {
            for (Update update : updates) {
                handleMessage(update);
            }
            return UpdatesListener.CONFIRMED_UPDATES_ALL;
        });
    }

    private void handleMessage(@NotNull Update update) {
        MyHttpClient httpClient = new MyHttpClient();

        long chatId = update.message().chat().id();
        String text = update.message().text();

        log.info("Получено сообщение: {} от {}", text, chatId);

        String[] args = text.split(" ");
        Command command = manager.commands().get(args[0]);

        if (command == null) {
            bot.execute(new SendMessage(chatId, "Комманда не найдена"));
        }
        else {
            command.execute(chatId, bot, httpClient, Arrays.stream(args).skip(1).toArray(String[]::new));
        }
    }
}

