package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.models.Link;
import backend.academy.bot.telegram.CommandManager;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;

public class HelpCommand extends Command {
    CommandManager manager;

    public HelpCommand(CommandManager manager) {
        super("/help", "вывод списка доступных команд");
        this.manager = manager;
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, Link link) {
        try {
            StringBuilder message = new StringBuilder();

            for (Command command : manager.commands().values()) {
                message.append(command.toString()).append("\n");
            }

            bot.execute(new SendMessage(chatId, message.toString()));
        } catch (IllegalArgumentException e) {
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
