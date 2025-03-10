package backend.academy.bot.telegram.commands;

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
}
