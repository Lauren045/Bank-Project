package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DepositValidatorTest {
    Bank bank;
    Account checking;
    Account savings;
    CommandOutput commandOutput;
    CommandValidator commandValidator;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandOutput = new CommandOutput();
        checking = new Checking("12345678", 2.5);
        savings = new Savings("00000001", 5.0);
        bank.addAccount(checking);
        bank.addAccount(savings);
        commandValidator = new CommandValidator(bank);
    }

    @Test
    public void valid_deposit_command() {
        boolean actual = commandValidator.validate("deposit 12345678 500");
        assertTrue(actual);
    }

    @Test
    public void deposit_command_in_uppercase() {
        boolean actual = commandValidator.validate("DEPOSIT 12345678 0");
        assertTrue(actual);
    }

    @Test
    public void deposit_2499_into_savings() {
        boolean actual = commandValidator.validate("deposit 00000001 2499");
        assertTrue(actual);
    }

    @Test
    public void deposit_2500_into_savings() {
        boolean actual = commandValidator.validate("deposit 00000001 2500");
        assertTrue(actual);
    }

    @Test
    public void deposit_999_into_checking() {
        boolean actual = commandValidator.validate("deposit 12345678 999");
        assertTrue(actual);
    }

    @Test
    public void deposit_1000_into_checking() {
        boolean actual = commandValidator.validate("deposit 12345678 1000");
        assertTrue(actual);
    }

    @Test
    public void depositing_0_into_savings() {
        boolean actual = commandValidator.validate("deposit 00000001 0");
        assertTrue(actual);
    }

    @Test
    public void depositing_0_into_checking() {
        boolean actual = commandValidator.validate("deposit 12345678 0");
        assertTrue(actual);
    }

    @Test
    public void depositing_0_point_1_into_savings() {
        boolean actual = commandValidator.validate("deposit 00000001 0.1");
        assertTrue(actual);
    }

    @Test
    public void depositing_0_point_1_into_checking() {
        boolean actual = commandValidator.validate("deposit 12345678 0.1");
        assertTrue(actual);
    }

    @Test
    public void deposit_into_cd() {
        Account cd = new CD("10000000", 5.0, 1500);
        bank.addAccount(cd);
        boolean actual = commandValidator.validate("deposit 10000000 2500");
        assertFalse(actual);
    }

    @Test
    public void deposit_negative_0_point_1() {
        boolean actual = commandValidator.validate("deposit 12345678 -0.1");
        assertFalse(actual);
    }

    @Test
    public void deposit_command_with_missing_id() {
        boolean actual = commandValidator.validate("deposit 500");
        assertFalse(actual);
    }

    @Test
    public void deposit_command_with_missing_amount() {
        boolean actual = commandValidator.validate("deposit 00000001");
        assertFalse(actual);
    }

    @Test
    public void deposit_command_with_missing_id_and_amount() {
        boolean actual = commandValidator.validate("deposit");
        assertFalse(actual);
    }

    @Test
    public void deposit_with_id_not_made_of_numbers() {
        boolean actual = commandValidator.validate("deposit id 500");
        assertFalse(actual);
    }

    @Test
    public void deposit_with_amount_not_made_of_numbers() {
        boolean actual = commandValidator.validate("deposit 00000001 amount");
        assertFalse(actual);
    }

    @Test
    public void deposit_into_account_that_does_not_exist() {
        boolean actual = commandValidator.validate("deposit 10000001 500");
        assertFalse(actual);
    }

    @Test
    public void deposit_with_extra_command() {
        boolean actual = commandValidator.validate("deposit 12345678 500 invalid");
        assertFalse(actual);
    }

    @Test
    public void misspelled_deposit_command() {
        boolean actual = commandValidator.validate("depposit 12345678 500");
        assertFalse(actual);
    }

    @Test
    public void depositing_2500_point_1_into_savings() {
        boolean actual = commandValidator.validate("deposit 00000001 2500.1");
        assertFalse(actual);
    }

    @Test
    public void depositing_1000_point_1_into_checking() {
        boolean actual = commandValidator.validate("deposit 12345678 1000.1");
        assertFalse(actual);
    }
}