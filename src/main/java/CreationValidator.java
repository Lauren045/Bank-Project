public class CreationValidator {

    public boolean validate(String[] command) {

        if (command.length != 4 && command.length != 5) {
            return false;
        }

        String accountType = command[1];
        String id = command[2];
        double apr = Double.parseDouble(command[3]);

        if ((accountType.equals("checking") || accountType.equals("savings")) && command.length != 4) {
            return false;
        }

        if (accountType.equals("cd") && command.length != 5) {
            return false;
        }

        if (!id.matches("\\d+") || id.length() != 8) {
            return false;
        }

        if (apr < 0 || apr > 10) {
            return false;
        }

        return true;
    }
}