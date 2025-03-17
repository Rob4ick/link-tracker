package backend.academy.bot.telegram;

import backend.academy.bot.telegram.commands.Command;
import com.pengrad.telegrambot.model.BotCommand;
import java.util.Map;

public class ListBotCommand {
    public static BotCommand[] getCommandList(CommandManager manager) {
        Map<String, Command> map = manager.commands();
        BotCommand[] list = new BotCommand[map.size()];

        int i = 1;
        for (Command command : map.values()) {
            if (command.name().equals("/start")) {
                list[0] = new BotCommand(command.name(), command.description());
            } else {
                list[i] = new BotCommand(command.name(), command.description());
                ++i;
            }
        }

        return list;
    }
}
