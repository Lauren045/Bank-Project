public class CreationValidator extends CommandValidator {

    public CreationValidator(Bank bank, CommandStorage commandStorage) {
        super(bank, commandStorage);
    }

    public boolean validate(String[] command) {

        String accountType = command[1].toLowerCase();
        String id = command[2];

        if (!accountType.equals("checking") && !accountType.equals("savings") && !accountType.equals("cd")) {
            return false;
        }

        if ((accountType.equals("checking") || accountType.equals("savings")) && command.length != 4) {
            return false;
        }

        if (accountType.equals("cd") && command.length != 5) {
            return false;
        }

        if (bank.getAccount(id) != null) {
            return false;
        }

        if (!id.matches("\\d+") || id.length() != 8) {
            return false;
        }

        try {
            double apr = Double.parseDouble(command[3]);

            if (apr < 0 || apr > 10) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }

        if (accountType.equals("cd")) {
            try {
                double balance = Double.parseDouble(command[4]);

                if (balance < 1000 || balance > 10000) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }
}