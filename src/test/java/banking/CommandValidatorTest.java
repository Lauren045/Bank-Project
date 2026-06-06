package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CommandValidatorTest {
    Bank bank;
    CommandValidator commandValidator;

    @Test
    public void invalid_empty_command() {
        bank = new Bank();
        commandValidator = new CommandValidator(bank);
        boolean actual = commandValidator.validate("");
        assertFalse(actual);
    }
}