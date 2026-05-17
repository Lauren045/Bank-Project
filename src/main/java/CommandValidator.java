public class CommandValidator {

    Bank bank;
    CommandStorage commandStorage;

    public CommandValidator(Bank bank, CommandStorage commandStorage) {
        this.bank = bank;
        this.commandStorage = commandStorage;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        if (parsed.length == 0) {
            return false;
        }

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                return false;
            }

            CreationValidator creationValidator = new CreationValidator(bank, commandStorage);

            boolean isValid = creationValidator.validate(parsed);

            if (!isValid) {
                commandStorage.store(command);
            }

            return isValid;
        }

        if (commandType.equals("deposit")) {

            if (parsed.length != 3) {
                return false;
            }

            DepositValidator depositValidator = new DepositValidator(bank, commandStorage);

            boolean isValid = depositValidator.validate(parsed);

            if (!isValid) {
                commandStorage.store(command);
            }

            return isValid;
        }

        return false;
    }
}