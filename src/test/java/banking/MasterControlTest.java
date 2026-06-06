package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MasterControlTest {

    MasterControl masterControl;
    Bank bank;
    CommandOutput commandOutput;
    CommandValidator commandValidator;
    CommandProcessor commandProcessor;
    List<String> input;
    List<String> expected;

    @BeforeEach
    void setUp() {
        input = new ArrayList<>();
        expected = new ArrayList<>();
        bank = new Bank();
        commandOutput = new CommandOutput(bank);
        commandValidator = new CommandValidator(bank);
        commandProcessor = new CommandProcessor(bank);
        masterControl = new MasterControl(commandValidator, commandProcessor, commandOutput);
    }

    private void assertSingleCommand(String command, List<String> actual) {
        assertEquals(1, actual.size());
        assertEquals(command, actual.get(0));
    }

    @Test
    void sample_make_sure_this_passes_unchanged_or_you_will_fail() {
        input.add("Create savings 12345678 0.6");
        input.add("Deposit 12345678 700");
        input.add("Deposit 12345678 5000");
        input.add("creAte cHecKing 98765432 0.01");
        input.add("Deposit 98765432 300");
        input.add("Transfer 98765432 12345678 300");
        input.add("Pass 1");
        input.add("Create cd 23456789 1.2 2000");
        List<String> actual = masterControl.start(input);

        assertEquals(5, actual.size());
        assertEquals("Savings 12345678 1000.50 0.60", actual.get(0));
        assertEquals("Deposit 12345678 700", actual.get(1));
        assertEquals("Transfer 98765432 12345678 300", actual.get(2));
        assertEquals("Cd 23456789 2000.00 1.20", actual.get(3));
        assertEquals("Deposit 12345678 5000", actual.get(4));
    }

    @Test
    public void setting_up_newly_created_checking() {
        input.add("create checking 12345678 1.5");
        expected.add("Checking 12345678 0.00 1.50");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void setting_up_newly_created_savings() {
        input.add("create savings 12345678 5.5");
        expected.add("Savings 12345678 0.00 5.50");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void setting_up_newly_created_cd() {
        input.add("create Cd 12345678 5.5 2500");
        expected.add("Cd 12345678 2500.00 5.50");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void depositing_into_account() {
        input.add("create checking 12345678 5.5");
        input.add("deposit 12345678 5.0");

        expected.add("Checking 12345678 5.00 5.50");
        expected.add("deposit 12345678 5.0");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void withdraw_from_account() {
        input.add("create checking 12345678 5.5");
        input.add("deposit 12345678 500");
        input.add("withdraw 12345678 200");

        expected.add("Checking 12345678 300.00 5.50");
        expected.add("deposit 12345678 500");
        expected.add("withdraw 12345678 200");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void transferring_between_accounts() {
        input.add("create savings 12345678 0.6");
        input.add("create checking 10000001 3.5");
        input.add("deposit 12345678 200");
        input.add("transfer 12345678 10000001 100");

        expected.add("Savings 12345678 100.00 0.60");
        expected.add("deposit 12345678 200");
        expected.add("transfer 12345678 10000001 100");
        expected.add("Checking 10000001 100.00 3.50");
        expected.add("transfer 12345678 10000001 100");

        List<String> actual = masterControl.start(input);
        assertEquals(expected, actual);
    }

    @Test
    public void valid_commands_with_multiple_invalid_commands() {
        input.add("Create savings 12345678 0.6");
        input.add("Deposit 12345678 700");
        input.add("Deposit 12345678 5000");
        input.add("creAte cHecKing 98765432 0.01");
        input.add("Deposit 98765432 300");
        input.add("Transfer 98765432 12345678 300");
        input.add("Pass 1");
        input.add("Create Cd 23456789 1.2 2000");

        expected.add("Savings 12345678 1000.50 0.60");
        expected.add("Deposit 12345678 700");
        expected.add("Transfer 98765432 12345678 300");
        expected.add("Cd 23456789 2000.00 1.20");
        expected.add("Deposit 12345678 5000");

        List<String> actual = masterControl.start(input);

        assertEquals(expected, actual);
    }

    @Test
    void type_in_create_command_is_invalid() {
        input.add("creat checking 12345678 1.0");

        List<String> actual = masterControl.start(input);

        assertSingleCommand("creat checking 12345678 1.0", actual);
    }

    @Test
    void type_in_deposit_command_is_invalid() {
        input.add("depositt 12345678 100");

        List<String> actual = masterControl.start(input);

        assertSingleCommand("depositt 12345678 100", actual);
    }

    @Test
    void two_type_commands_both_invalid() {
        input.add("creat checking 12345678 1.0");
        input.add("depositt 12345678 100");

        List<String> actual = masterControl.start(input);

        assertEquals(2, actual.size());
        assertEquals("creat checking 12345678 1.0", actual.get(0));
        assertEquals("depositt 12345678 100", actual.get(1));
    }

    @Test
    void invalid_to_create_accounts_with_same_id() {
        input.add("create checking 12345678 1.0");
        input.add("create checking 12345678 1.0");

        List<String> actual = masterControl.start(input);

        assertEquals(2, actual.size());
        assertEquals("create checking 12345678 1.0", actual.get(1));
    }
}