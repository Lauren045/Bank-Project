import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CommandValidatorTest {
    Bank bank;
    CommandStorage commandStorage;
    CommandValidator commandValidator;

    @Test
    public void invalid_empty_command() {
        bank = new Bank();
        commandValidator = new CommandValidator(bank, commandStorage);
        boolean actual = commandValidator.validate("");
        assertFalse(actual);
    }
}