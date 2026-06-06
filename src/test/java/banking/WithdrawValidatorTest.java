package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WithdrawValidatorTest {
    Bank bank;
    Account checking;
    Account savings;
    Account cd;
    CommandValidator commandValidator;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking = new Checking("12345678", 2.5);
        savings = new Savings("00000001", 5.0);
        cd = new Cd("10000001", 5.5, 1000);
        bank.addAccount(checking);
        bank.addAccount(savings);
        bank.addAccount(cd);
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
    public void withdraw_command_in_uppercase() {
        boolean actual = commandValidator.validate("WITHDRAW 12345678 100");
        assertTrue(actual);
    }

    @Test
    public void withdraw_negative_0_point_1_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 -0.1");
        assertFalse(actual);
    }

    @Test
    public void withdraw_0_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 0");
        assertTrue(actual);
    }

    @Test
    public void withdraw_0_point_1_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 0.1");
        assertTrue(actual);
    }

    @Test
    public void withdraw_399_point_9_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 399.9");
        assertTrue(actual);
    }

    @Test
    public void withdraw_400_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 400");
        assertTrue(actual);
    }

    @Test
    public void withdraw_400_point_1_from_checking() {
        boolean actual = commandValidator.validate("withdraw 12345678 400.1");
        assertFalse(actual);
    }

    @Test
    public void withdraw_negative_0_point_1_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 -0.1");
        assertFalse(actual);
    }

    @Test
    public void withdraw_0_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 0");
        assertTrue(actual);
    }

    @Test
    public void withdraw_0_point_1_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 0.1");
        assertTrue(actual);
    }

    @Test
    public void withdraw_999_point_9_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 999.9");
        assertTrue(actual);
    }

    @Test
    public void withdraw_1000_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 1000");
        assertTrue(actual);
    }

    @Test
    public void withdraw_1000_point_one_from_savings() {
        boolean actual = commandValidator.validate("withdraw 00000001 1000.1");
        assertFalse(actual);
    }

    @Test
    public void withdraw_from_savings_more_than_once_this_month() {
        bank.withdrawMoneyById("00000001", 500);
        boolean actual = commandValidator.validate("withdraw 00000001 500");
        assertFalse(actual);
    }

    @Test
    public void withdraw_from_cd_after_12_months_have_passed() {
        bank.passTime(12);
        boolean actual = commandValidator.validate("withdraw 10000001 1500");
        assertTrue(actual);
    }

    @Test
    public void withdraw_from_cd_that_is_not_12_months_old() {
        bank.passTime(1);
        boolean actual = commandValidator.validate("withdraw 10000001 1500");
        assertFalse(actual);
    }

    @Test
    public void withdraw_not_full_balance_in_cd() {
        bank.passTime(12);
        boolean actual = commandValidator.validate("withdraw 10000001 200");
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
    public void withdraw_command_with_missing_id_and_amount() {
        boolean actual = commandValidator.validate("withdraw");
        assertFalse(actual);
    }

    @Test
    public void withdraw_command_with_id_not_made_of_digits() {
        boolean actual = commandValidator.validate("withdraw id 100");
        assertFalse(actual);
    }

    @Test
    public void withdraw_command_with_amount_not_made_of_digits() {
        boolean actual = commandValidator.validate("withdraw 12345678 amount");
        assertFalse(actual);
    }

    @Test
    public void withdraw_from_account_that_does_not_exist() {
        boolean actual = commandValidator.validate("withdraw 123 100");
        assertFalse(actual);
    }

    @Test
    public void withdraw_command_with_extra_argument() {
        boolean actual = commandValidator.validate("withdraw 12345678 100 invalid");
        assertFalse(actual);
    }

    @Test
    public void misspelled_withdraw_command() {
        boolean actual = commandValidator.validate("withdraww 12345678 100");
        assertFalse(actual);
    }
}