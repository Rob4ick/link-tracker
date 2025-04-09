package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.models.Link;
import backend.academy.bot.telegram.CommandManager;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

@Service
@Order(2)
public class HelpCommand extends Command {
    private CommandManager manager;

    public HelpCommand() {
        super("/help", "вывод списка доступных команд");
    }

    @Autowired
    public void setManager(@Lazy CommandManager manager) {
        this.manager = manager;
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, BotClient httpClient, Link link) {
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
