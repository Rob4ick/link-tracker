package backend.academy.bot.services;

import backend.academy.bot.config.BotConfig;
import backend.academy.dto.LinkUpdate;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BotService {
    private final BotConfig botConfig;
    private TelegramBot bot;

    @PostConstruct
    public void init() {
        this.bot = new TelegramBot(botConfig.telegramToken());
    }

    public void processUpdate(LinkUpdate update) {
        update.tgChatIds().forEach(chatId -> {
            sendMessage(chatId, update.url(), update.description());
        });
    }

    public void sendMessage(Long chatId, String url, String description) {
        log.info("Пользователю с айди %d отправленно сообщение".formatted(chatId));
        bot.execute(new SendMessage(chatId, url + ": " + description));
    }
}
