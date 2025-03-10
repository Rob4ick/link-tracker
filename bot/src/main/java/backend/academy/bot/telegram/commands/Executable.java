package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import backend.academy.bot.models.Link;
import com.pengrad.telegrambot.TelegramBot;

public interface Executable {
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, Link link);
}
