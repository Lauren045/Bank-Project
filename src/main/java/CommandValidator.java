public class CommandValidator {

    Bank bank;
    CommandOutput commandOutput;

    public CommandValidator(Bank bank, CommandOutput commandOutput) {
        this.bank = bank;
        this.commandOutput = commandOutput;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        if (parsed.length == 0) {
            commandOutput.store(command);
            return false;
        }

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                commandOutput.store(command);
                return false;
            }

            CreationValidator creationValidator = new CreationValidator(bank, commandOutput);

            boolean isValid = creationValidator.validate(parsed);

            if (!isValid) {
                commandOutput.store(command);
            }

            return isValid;
        }

        if (commandType.equals("deposit")) {

            if (parsed.length != 3) {
                commandOutput.store(command);
                return false;
            }

            DepositValidator depositValidator = new DepositValidator(bank, commandOutput);

            boolean isValid = depositValidator.validate(parsed);

            if (!isValid) {
                commandOutput.store(command);
            }

            return isValid;
        }

        commandOutput.store(command);
        return false;
    }
}