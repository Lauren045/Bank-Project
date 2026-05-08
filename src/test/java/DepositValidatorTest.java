import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DepositValidatorTest {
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
    public void depositing_0_into_account() {
        boolean actual = commandValidator.validate("deposit 12345678 0");
        assertTrue(actual);
    }

    @Test
    public void deposit_negative_0_point_1() {
        boolean actual = commandValidator.validate("deposit 12345678 -0.1");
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