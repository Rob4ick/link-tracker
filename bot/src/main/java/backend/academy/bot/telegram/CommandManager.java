package backend.academy.bot.telegram;

import backend.academy.bot.telegram.commands.Command;
import lombok.Getter;
import java.util.HashMap;

@Getter
public class CommandManager {
    private final HashMap<String, Command> commands = new HashMap<String, Command>();

    public void addCommand(Command command){
        commands.put(command.name(), command);
    }
}
