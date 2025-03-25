package backend.academy.bot.telegram;

import backend.academy.bot.telegram.commands.Command;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Getter
@Component
public class CommandManager {
    private final ConcurrentMap<String, Command> commands = new ConcurrentHashMap<>();

    public CommandManager(List<Command> commandList) {
        for (Command command : commandList) {
            commands.put(command.name(), command);
        }
    }
}
