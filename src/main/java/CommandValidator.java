public class CommandValidator {

    Bank bank;

    public CommandValidator(Bank bank) {
        this.bank = bank;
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

            CreationValidator creationValidator = new CreationValidator(bank);

            return creationValidator.validate(parsed);
        }

        if (commandType.equals("deposit")) {

            if (parsed.length != 3) {
                return false;
            }

            DepositValidator depositValidator = new DepositValidator(bank);

            return depositValidator.validate(parsed);
        }

        return false;
    }
}