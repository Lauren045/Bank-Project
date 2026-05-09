public class DepositValidator {

    private Bank bank;

    public DepositValidator(Bank bank) {
        this.bank = bank;
    }

    public boolean validate(String[] command) {
        String id = command[1];
        Account account = bank.getAccount(id);

        if (account == null) {
            return false;
        }

        try {
            double amount = Double.parseDouble(command[2]);

            return account.canDeposit(amount);

        } catch (NumberFormatException e) {
            return false;
        }
    }
}