package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.models.Link;
import backend.academy.dto.ApiErrorResponse;
import backend.academy.dto.LinkResponse;
import backend.academy.dto.RemoveLinkRequest;
import backend.academy.exceptions.ApiException;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UntrackCommand extends Command {

    public UntrackCommand() {
        super("/untrack", "прекратить отслеживание ссылки");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, Link link) {
        try {
            LinkResponse response = httpClient.removeLink(chatId, new RemoveLinkRequest(link.url()));
            bot.execute(new SendMessage(chatId, "Ссылка успешно убрана"));
        } catch (ApiException e) {
            ApiErrorResponse response = e.apiErrorResponse();

            switch (response.code()) {
                case "404":
                    bot.execute(new SendMessage(chatId, response.description()));
                    break;
                case "400":
                    log.error(response.exceptionMessage());
            }
        }
    }
}
