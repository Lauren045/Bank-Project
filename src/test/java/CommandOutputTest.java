import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandOutputTest {
    Bank bank;
    CommandOutput commandOutput;
    CommandValidator commandValidator;
    List<String> expected;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandOutput = new CommandOutput();
        commandValidator = new CommandValidator(bank, commandOutput);
        expected = new ArrayList<>();
    }

    @Test
    public void store_one_invalid_creation_command() {
        commandValidator.validate("create ira 12345678 2.5");
        List<String> actual = commandOutput.getCommands();
        expected.add("create ira 12345678 2.5");
        assertEquals(expected, actual);
    }

    @Test
    public void store_one_invalid_deposit_command() {
        commandValidator.validate("deposit 123 100");
        List<String> actual = commandOutput.getCommands();
        expected.add("deposit 123 100");
        assertEquals(expected, actual);
    }
}