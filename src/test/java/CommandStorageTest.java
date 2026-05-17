import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandStorageTest {
    Bank bank;
    CommandValidator commandValidator;
    CommandStorage commandStorage;
    List<String> expected;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandStorage = new CommandStorage();
        commandValidator = new CommandValidator(bank, commandStorage);
        expected = new ArrayList<>();
    }

    @Test
    public void store_one_invalid_creation_command() {
        commandValidator.validate("create ira 12345678 2.5");
        List<String> actual = commandStorage.getCommands();
        expected.add("create ira 12345678 2.5");
        assertEquals(expected, actual);
    }

    @Test
    public void store_one_invalid_deposit_command() {
        commandValidator.validate("deposit 123 100");
        List<String> actual = commandStorage.getCommands();
        expected.add("deposit 123 100");
        assertEquals(expected, actual);
    }
}