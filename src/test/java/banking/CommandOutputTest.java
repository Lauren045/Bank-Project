package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandOutputTest {
    Bank bank;
    CommandOutput commandOutput;
    CommandProcessor commandProcessor;
    List<String> expected;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandOutput = new CommandOutput(bank);
        commandProcessor = new CommandProcessor(bank);
        expected = new ArrayList<>();
    }

    @Test
    public void setting_up_newly_created_checking() {
        Account checking = new Checking("12345678", 1.5);
        bank.addAccount(checking);
        List<String> actual = commandOutput.getCommands();
        expected.add("Checking 12345678 0.00 1.50");
        assertEquals(expected, actual);
    }

    @Test
    public void setting_up_newly_created_savings() {
        Account savings = new Savings("00000001", 0.6);
        bank.addAccount(savings);
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 00000001 0.00 0.60");
        assertEquals(expected, actual);
    }

    @Test
    public void setting_up_newly_created_cd() {
        Account cd = new CD("00000001", 5.0, 1000);
        bank.addAccount(cd);
        List<String> actual = commandOutput.getCommands();
        expected.add("CD 00000001 1000.00 5.00");
        assertEquals(expected, actual);
    }

    @Test
    public void depositing_into_account() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("deposit 12345678 200");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 200.00 0.60");
        expected.add("deposit 12345678 200");
        assertEquals(expected, actual);
    }

    @Test
    public void withdraw_from_account() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("deposit 12345678 200");
        commandProcessor.process("withdraw 12345678 100");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 100.00 0.60");
        expected.add("deposit 12345678 200");
        expected.add("withdraw 12345678 100");
        assertEquals(expected, actual);
    }

    @Test
    public void transferring_between_accounts() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("create checking 10000001 3.5");
        commandProcessor.process("deposit 12345678 200");
        commandProcessor.process("transfer 12345678 10000001 100");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 100.00 0.60");
        expected.add("deposit 12345678 200");
        expected.add("transfer 12345678 10000001 100");
        expected.add("Checking 10000001 100.00 3.50");
        expected.add("transfer 12345678 10000001 100");
        assertEquals(expected, actual);
    }

    @Test
    public void valid_commands_with_one_invalid_command() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("deposit 12345678 200");
        commandOutput.addInvalidCommand("deposit 12345678 5000");
        commandProcessor.process("deposit 12345678 300");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 500.00 0.60");
        expected.add("deposit 12345678 200");
        expected.add("deposit 12345678 300");
        expected.add("deposit 12345678 5000");
        assertEquals(expected, actual);
    }

    @Test
    public void multiple_accounts_with_invalid_commands() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("create checking 10000001 1.5");
        commandProcessor.process("deposit 12345678 200");
        commandOutput.addInvalidCommand("deposit 12345678 5000");
        commandProcessor.process("deposit 10000001 300");
        commandOutput.addInvalidCommand("deposit 10000001 2500");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 200.00 0.60");
        expected.add("deposit 12345678 200");
        expected.add("Checking 10000001 300.00 1.50");
        expected.add("deposit 10000001 300");
        expected.add("deposit 12345678 5000");
        expected.add("deposit 10000001 2500");
        assertEquals(expected, actual);
    }

    @Test
    public void close_account_as_if_it_never_existed() {
        commandProcessor.process("create savings 12345678 0.6");
        commandProcessor.process("deposit 12345678 300");
        commandProcessor.process("create checking 10000001 1.6");
        commandProcessor.process("pass 1");
        List<String> actual = commandOutput.getCommands();
        expected.add("Savings 12345678 300.15 0.60");
        expected.add("deposit 12345678 300");
        assertEquals(expected, actual);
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