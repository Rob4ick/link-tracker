package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.models.Link;
import backend.academy.exceptions.ApiException;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Order(1)
public class StartCommand extends Command {
    public StartCommand() {
        super("/start", "регистрация пользователя");
    }

    @Override
    public void execute(Long chatId, TelegramBot bot, BotClient httpClient, Link link) {
        String HELLO_MESSAGE = "Привет, это бот для отслеживания ссылок."
                + " Вы успешно зарегистрированы. Для справки по командам введите /help";
        SendMessage message = new SendMessage(chatId, HELLO_MESSAGE);

        try {
            httpClient.userRegistration(chatId);

            bot.execute(message);
        } catch (ApiException e) {
            log.error("Некорректные параметры запроса");
            System.out.println(e.apiErrorResponse());
            bot.execute(new SendMessage(chatId, e.getMessage()));
        }
    }
}
