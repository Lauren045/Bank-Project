public class CommandValidator {

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        if (parsed[0].equals("create")) {
            if (parsed[1].equals("checking") || parsed[1].equals("savings") || parsed[1].equals("cd")) {
                return true;
            }
        }

        return false;
    }
}