public class CommandValidator {

    Bank bank;
    CommandOutput commandOutput;

    public CommandValidator(Bank bank, CommandOutput commandOutput) {
        this.bank = bank;
        this.commandOutput = commandOutput;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        boolean isValid = true;

        if (parsed.length == 0) {
            commandOutput.store(command);
            return false;
        }

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                isValid = false;
            } else {
                CreationValidator creationValidator = new CreationValidator(bank, commandOutput);

                isValid = creationValidator.validate(parsed);
            }
        } else if (commandType.equals("deposit")) {
            if (parsed.length != 3) {
                isValid = false;
            } else {
                DepositValidator depositValidator = new DepositValidator(bank, commandOutput);

                isValid = depositValidator.validate(parsed);
            }
        } else {
            isValid = false;
        }

        if (!isValid) {
            commandOutput.store(command);
        }

        return isValid;
    }
}