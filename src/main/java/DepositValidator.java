public class DepositValidator {

    private Bank bank;

    public DepositValidator(Bank bank) {
        this.bank = bank;
    }

    public boolean validate(String[] command) {
        String id = command[1];

        try {
            double amount = Double.parseDouble(command[2]);

            Account account = bank.getAccount(id);

            if (amount < 0) {
                return false;
            }

            if (account instanceof Savings) {
                if (amount > 2500) {
                    return false;
                }
            }
            else if (account instanceof Checking) {
                if (amount > 1000) {
                    return false;
                }
            }
            else {
                return false;
            }

        } catch (NumberFormatException e) {
            return false;
        }

        return true;
    }
}