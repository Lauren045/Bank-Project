package banking;

import java.util.List;

public class MasterControl {
    private CommandValidator commandValidator;
    private CommandProcessor commandProcessor;
    private CommandOutput commandOutput;

    public MasterControl(CommandValidator commandValidator, CommandProcessor commandProcessor, CommandOutput commandOutput) {
        this.commandValidator = commandValidator;
        this.commandProcessor = commandProcessor;
        this.commandOutput = commandOutput;
    }

    public List<String> start(List<String> input) {
        for (String command : input) {
            if (commandValidator.validate(command)) {
                commandProcessor.process(command);
            } else {
                commandOutput.addInvalidCommand(command);
            }
        }
        return commandOutput.getCommands();
    }
}