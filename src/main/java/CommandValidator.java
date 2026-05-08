public class CommandValidator {

    private CreationValidator creationValidator;
    private DepositValidator depositValidator;

    public CommandValidator(Bank bank) {
        this.creationValidator = new CreationValidator(bank);
        this.depositValidator = new DepositValidator(bank);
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

            return creationValidator.validate(parsed);
        }

        if (commandType.equals("deposit")) {

            if (parsed.length != 3) {
                return false;
            }

            return depositValidator.validate(parsed);
        }

        return false;
    }
}