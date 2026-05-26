package banking;

public class WithdrawValidator extends CommandValidator {

    public WithdrawValidator(Bank bank) {
        super(bank);
    }

    public boolean validate(String[] command) {

        String id = command[1];
        Account account = bank.getAccount(id);

        if (account == null) {
            return false;
        }

        try {
            double amount = Double.parseDouble(command[2]);

            return account.canWithdraw(amount);

        } catch (NumberFormatException e) {
            return false;
        }
    }
}