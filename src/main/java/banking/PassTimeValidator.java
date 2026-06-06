package banking;

public class PassTimeValidator extends CommandValidator {

    public PassTimeValidator(Bank bank) {
        super(bank);
    }

    public boolean validate(String[] command) {
        try {
            int months = Integer.parseInt(command[1]);

            if (months >= 1 && months <= 60) {
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
