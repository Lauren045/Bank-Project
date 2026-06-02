package banking;

public class CommandValidator {

    Bank bank;

    public CommandValidator(Bank bank) {
        this.bank = bank;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                return false;
            } else {
                CreationValidator creationValidator = new CreationValidator(bank);

                return creationValidator.validate(parsed);
            }
        } else if (commandType.equals("deposit")) {
            if (parsed.length != 3) {
                return false;
            } else {
                DepositValidator depositValidator = new DepositValidator(bank);

                return depositValidator.validate(parsed);
            }
        } else if (commandType.equals("withdraw")) {
            if (parsed.length != 3) {
                return false;
            } else {
                WithdrawValidator withdrawValidator = new WithdrawValidator(bank);

                return withdrawValidator.validate(parsed);
            }
        } else if (commandType.equals("transfer")) {
            if (parsed.length != 4) {
                return false;
            } else {
                TransferValidator transferValidator = new TransferValidator(bank);

                return transferValidator.validate(parsed);
            }
        } else if (commandType.equals("pass")) {
            if (parsed.length != 2) {
                return false;
            } else {
                PassTimeValidator passTimeValidator = new PassTimeValidator(bank);

                return passTimeValidator.validate(parsed);
            }
        } else {
            return false;
        }
    }
}