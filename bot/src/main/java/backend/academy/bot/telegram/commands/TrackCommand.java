package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.models.Link;
import backend.academy.dto.AddLinkRequest;
import backend.academy.exceptions.ApiException;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;

public class TrackCommand extends Command {
    public TrackCommand() {
        super("/track", "начать отслеживание ссылки");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, Link link) {
        try {
            AddLinkRequest request = new AddLinkRequest(link.url(), link.tags(), link.filters());

            httpClient.addLinkTracking(chatId, request);
            bot.execute(new SendMessage(chatId, "Ссылка успешно добавлена"));
        } catch (ApiException e) {
            bot.execute(new SendMessage(chatId, "Ссылка не поддерживается"));
        } catch (IllegalArgumentException e) {
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
