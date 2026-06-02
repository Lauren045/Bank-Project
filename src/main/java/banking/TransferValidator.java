package banking;

public class TransferValidator extends CommandValidator {

    public TransferValidator(Bank bank) {
        super(bank);
    }

    public boolean validate(String[] command) {
        String fromId = command[1];
        String toId = command[2];
        Account fromAccount = bank.getAccount(fromId);
        Account toAccount = bank.getAccount(toId);

        if (fromAccount == null || toAccount == null) {
            return false;
        }

        if (fromAccount instanceof CD) {
            return false;
        }

        try {
            double amount = Double.parseDouble(command[3]);

            if (fromAccount.canWithdraw(amount) && toAccount.canDeposit(amount)) {
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }
}