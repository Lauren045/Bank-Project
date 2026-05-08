public class CommandValidator {

    private CreationValidator creationValidator;

    public CommandValidator(CreationValidator creationValidator) {
        this.creationValidator = creationValidator;
    }

    public boolean validate(String command) {
        String[] parsed = command.split(" ");

        if (parsed.length == 0) {
            return false;
        }

        if (parsed[0].equals("create")) {
            return creationValidator.validate(parsed);
        }

        return false;
    }
}