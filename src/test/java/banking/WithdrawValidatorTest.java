package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WithdrawValidatorTest {
    Bank bank;
    Account checking;
    Account savings;
    CommandValidator commandValidator;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking = new Checking("12345678", 2.5);
        savings = new Savings("00000001", 5.0);
        bank.addAccount(checking);
        bank.addAccount(savings);
        commandValidator = new CommandValidator(bank);
    }

    @Test
    public void withdraw_100_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 100");
        assertTrue(actual);
    }

    @Test
    public void withdraw_100_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 100");
        assertTrue(actual);
    }

    @Test
    public void withdraw_0_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 0");
        assertTrue(actual);
    }

    @Test
    public void withdraw_0_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 0");
        assertTrue(actual);
    }

    @Test
    public void withdraw_1000_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 1000");
        assertTrue(actual);
    }

    @Test
    public void withdraw_1001_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 1001");
        assertFalse(actual);
    }

    @Test
    public void withdraw_negative_0_point_1_from_account() {
        boolean actual = commandValidator.validate("withdraw 12345678 -0.1");
        assertFalse(actual);
    }

    @Test
    public void withdraw_command_with_missing_id() {
        boolean actual = commandValidator.validate("withdraw 100");
        assertFalse(actual);
    }

    @Test
    public void withdraw_command_with_missing_amount() {
        boolean actual = commandValidator.validate("withdraw 12345678");
        assertFalse(actual);
    }

    @Test
    public void withdraw_from_account_that_does_not_exist() {
        boolean actual = commandValidator.validate("withdraw 123 100");
        assertFalse(actual);
    }
}