package backend.academy.bot.telegram.commands;

import com.pengrad.telegrambot.TelegramBot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public abstract class Command implements Executable {
    private final String name;
    private final String description;

    @Override
    public String toString() {
        return name + " - " + description;
    }

    final void checkSize(int size, String[] args) {
        if (args.length != size) {
            throw new IllegalArgumentException("Комманда не поддерживает такое количество аргументов");
        }
    }


}
