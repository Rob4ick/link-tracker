package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.models.Link;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.stereotype.Service;

@Service
public class ListCommand extends Command {
    public ListCommand() {
        super("/list", "показать список отслеживаемых ссылок");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, BotClient httpClient, Link l) {
        try {
            ListLinksResponse response = httpClient.getAllLinks(chatId);

            StringBuilder message = new StringBuilder();

            if (response.size() == 0) {
                message.append("Вы пока ничего не отслеживаете(");
            } else {
                for (LinkResponse link : response.links()) {
                    Link currentLink = new Link(link.url(), link.tags(), link.filters());
                    message.append(currentLink.view());
                }
            }
            bot.execute(new SendMessage(chatId, message.toString()));
        } catch (NullPointerException e) {
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
