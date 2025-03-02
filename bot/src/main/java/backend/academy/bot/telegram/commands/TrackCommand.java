package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.dto.AddLinkRequest;
import backend.academy.exceptions.ApiException;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import java.util.List;

public class TrackCommand extends Command {
    public TrackCommand() {
        super("/track", "начать отслеживание ссылки");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, String[] args) {
        try {
            checkSize(1, args);
            AddLinkRequest link = new AddLinkRequest(args[0], null, null);

            httpClient.addLinkTracking(chatId, link);
            bot.execute(new SendMessage(chatId, "Ссылка успешно добавлена"));
        } catch (ApiException e) {
            bot.execute(new SendMessage(chatId, "Ссылка не поддерживается"));
        } catch (IllegalArgumentException e) {
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
