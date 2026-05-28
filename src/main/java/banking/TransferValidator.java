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

        return true;
    }
}