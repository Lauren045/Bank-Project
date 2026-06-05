package banking;

public class CommandValidator {

    Bank bank;

    public CommandValidator(Bank bank) {
        this.bank = bank;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        boolean isValid = true;

        if (parsed.length == 0) {
            return false;
        }

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                isValid = false;
            } else {
                CreationValidator creationValidator = new CreationValidator(bank);

                isValid = creationValidator.validate(parsed);
            }
        } else if (commandType.equals("deposit")) {
            if (parsed.length != 3) {
                isValid = false;
            } else {
                DepositValidator depositValidator = new DepositValidator(bank);

                isValid = depositValidator.validate(parsed);
            }
        } else {
            isValid = false;
        }

        return isValid;
    }
}