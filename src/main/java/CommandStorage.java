import java.util.ArrayList;
import java.util.List;

public class CommandStorage {

    private List<String> commands;

    public CommandStorage() {
        commands = new ArrayList<>();
    }

    public List<String> getCommands() {
        return commands;
    }

    public void store(String command) {
        commands.add(command);
    }
}