package backend.academy.bot.telegram.commands;

import backend.academy.bot.client.BotClient;
import backend.academy.bot.models.Link;
import com.pengrad.telegrambot.TelegramBot;

public interface Executable {
    public void execute(Long chatId, TelegramBot bot, BotClient httpClient, Link link);
}
