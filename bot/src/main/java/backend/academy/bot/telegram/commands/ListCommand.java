package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.ListLinksResponse;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;

public class ListCommand extends Command {
    public ListCommand() {
        super("/list", "показать список отслеживаемых ссылок");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, String[] args) {
        try {
            checkSize(0, args);
            ListLinksResponse response =  httpClient.getAllLinks(chatId);

            StringBuilder message = new StringBuilder();

            for (LinkResponse link : response.links()) {
                message.append(link.print());
            }

            bot.execute(new SendMessage(chatId, message.toString()));
        } catch (NullPointerException e) {
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
