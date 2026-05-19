import java.util.ArrayList;
import java.util.List;

public class CommandOutput {

    private List<String> commands;

    public CommandOutput() {
        commands = new ArrayList<>();
    }

    public List<String> getCommands() {
        return commands;
    }

    public void store(String command) {
        commands.add(command);
    }
}