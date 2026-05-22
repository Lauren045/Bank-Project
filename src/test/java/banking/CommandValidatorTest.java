package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CommandValidatorTest {
    Bank bank;
    CommandOutput commandOutput;
    CommandValidator commandValidator;

    @Test
    public void invalid_empty_command() {
        bank = new Bank();
        commandOutput = new CommandOutput();
        commandValidator = new CommandValidator(bank);
        boolean actual = commandValidator.validate("");
        assertFalse(actual);
    }
}