public class CommandValidator {

    private Bank bank;
    private CreationValidator creationValidator;

    public CommandValidator(Bank bank) {
        this.bank = bank;
        this.creationValidator = new CreationValidator();
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        if (parsed.length == 0) {
            return false;
        }

        if (parsed[0].equalsIgnoreCase("create")) {
            if (parsed.length != 4 && parsed.length != 5) {
                return false;
            }

            if (bank.getAccount(parsed[2]) != null) {
                return false;
            }

            return creationValidator.validate(parsed);
        }

        return false;
    }
}