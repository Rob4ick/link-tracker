package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.MyHttpClient;
import com.pengrad.telegrambot.TelegramBot;

public interface Executable {
    public void execute(Long chatId, TelegramBot bot, MyHttpClient httpClient, String[] args);
}
