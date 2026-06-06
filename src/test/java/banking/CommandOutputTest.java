package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandOutputTest {
    Bank bank;
    CommandOutput commandOutput;
    List<String> expected;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandOutput = new CommandOutput(bank);
        expected = new ArrayList<>();
    }

    @Test
    public void store_empty_command() {
        commandOutput.addInvalidCommand("");
        List<String> actual = commandOutput.getCommands();
        expected.add("");
        assertEquals(expected, actual);
    }

    @Test
    public void store_one_invalid_creation_command() {
        commandOutput.addInvalidCommand("create ira 12345678 2.5");
        List<String> actual = commandOutput.getCommands();
        expected.add("create ira 12345678 2.5");
        assertEquals(expected, actual);
    }

    @Test
    public void store_one_invalid_deposit_command() {
        commandOutput.addInvalidCommand("deposit 123 100");
        List<String> actual = commandOutput.getCommands();
        expected.add("deposit 123 100");
        assertEquals(expected, actual);
    }

    @Test
    public void store_misspelled_command() {
        commandOutput.addInvalidCommand("depsit 12345678 100");
        List<String> actual = commandOutput.getCommands();
        expected.add("depsit 12345678 100");
        assertEquals(expected, actual);
    }

    @Test
    public void store_command_with_incorrect_number_of_arguments() {
        commandOutput.addInvalidCommand("create checking");
        List<String> actual = commandOutput.getCommands();
        expected.add("create checking");
        assertEquals(expected, actual);
    }

    @Test
    public void store_multiple_invalid_commands() {
        commandOutput.addInvalidCommand("create ira 12345678 2.5");
        commandOutput.addInvalidCommand("create checking");
        commandOutput.addInvalidCommand("deposit 12345678");
        List<String> actual = commandOutput.getCommands();
        expected.add("create ira 12345678 2.5");
        expected.add("create checking");
        expected.add("deposit 12345678");
        assertEquals(expected, actual);
    }
}