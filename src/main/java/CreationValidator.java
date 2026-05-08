public class CreationValidator {

    public boolean validate(String[] command) {

        if (command.length < 3) {
            return false;
        }

        if (command[1].equals("checking") || command[1].equals("savings") || command[1].equals("cd")) {
            return true;
        }

        return false;
    }
}