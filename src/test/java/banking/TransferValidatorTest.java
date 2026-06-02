package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TransferValidatorTest {

    Bank bank;
    CommandValidator commandValidator;
    Account checking1;
    Account checking2;
    Account savings1;
    Account savings2;
    Account cd;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking1 = new Checking("12345678", 2.5);
        checking2 = new Checking("87654321", 3.0);
        savings1 = new Savings("00000001", 5.0);
        savings2 = new Savings("10000000", 6.5);
        cd = new CD("10000001", 5.5, 500);
        bank.addAccount(checking1);
        bank.addAccount(checking2);
        bank.addAccount(savings1);
        bank.addAccount(savings2);
        bank.addAccount(cd);
        commandValidator = new CommandValidator(bank);
    }

    @Test
    public void transfer_from_checking_to_checking() {
        boolean actual = commandValidator.validate("transfer 12345678 87654321 200");
        assertTrue(actual);
    }

    @Test
    public void transfer_from_checking_to_savings() {
        boolean actual = commandValidator.validate("transfer 12345678 00000001 200");
        assertTrue(actual);
    }

    @Test
    public void transfer_from_savings_to_savings() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 200");
        assertTrue(actual);
    }

    @Test
    public void transfer_from_savings_to_checking() {
        boolean actual = commandValidator.validate("transfer 00000001 12345678 200");
        assertTrue(actual);
    }

    @Test
    public void transfer_from_cd_to_another_account() {
        boolean actual = commandValidator.validate("transfer 10000001 12345678 200");
        assertFalse(actual);
    }

    @Test
    public void transfer_from_checking_to_cd() {
        boolean actual = commandValidator.validate("transfer 12345678 10000001 200");
        assertFalse(actual);
    }

    @Test
    public void transfer_from_savings_to_cd() {
        boolean actual = commandValidator.validate("transfer 00000001 10000001 200");
        assertFalse(actual);
    }

    @Test
    public void transferring_negative_0_point_1_from_checking_another_account() {
        boolean actual = commandValidator.validate("transfer 12345678 10000000 -0.1");
        assertFalse(actual);
    }

    @Test
    public void transferring_negative_point_one_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 -0.1");
        assertFalse(actual);
    }

    @Test
    public void transferring_0_from_checking_another_account() {
        boolean actual = commandValidator.validate("transfer 12345678 10000000 0");
        assertTrue(actual);
    }

    @Test
    public void transferring_0_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 0");
        assertTrue(actual);
    }

    @Test
    public void transferring_0_point_1_from_checking_another_account() {
        boolean actual = commandValidator.validate("transfer 12345678 10000000 0.1");
        assertTrue(actual);
    }

    @Test
    public void transferring_0_point_1_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 0.1");
        assertTrue(actual);
    }

    @Test
    public void transferring_999_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 999");
        assertTrue(actual);
    }

    @Test
    public void transferring_1000_from_savings_to_another_savings() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 1000");
        assertTrue(actual);
    }

    @Test
    public void transferring_1000_from_savings_to_checking() {
        boolean actual = commandValidator.validate("transfer 00000001 12345678 1000");
        assertTrue(actual);
    }

    @Test
    public void transferring_1000_point_1_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 1000.1");
        assertFalse(actual);
    }

    @Test
    public void transferring_399_from_checking_to_another_account() {
        boolean actual = commandValidator.validate("transfer 12345678 87654321 399");
        assertTrue(actual);
    }

    @Test
    public void transferring_400_from_checking_to_another_checking() {
        boolean actual = commandValidator.validate("transfer 12345678 87654321 400");
        assertTrue(actual);
    }

    @Test
    public void transferring_400_from_checking_to_savings() {
        boolean actual = commandValidator.validate("transfer 12345678 10000000 400");
        assertTrue(actual);
    }

    @Test
    public void transferring_400_point_1_from_checking_to_another_account() {
        boolean actual = commandValidator.validate("transfer 12345678 10000000 400.1");
        assertFalse(actual);
    }

    @Test
    public void transferring_1001_from_savings_to_another_account() {
        boolean actual = commandValidator.validate("transfer 00000001 10000000 1001");
        assertFalse(actual);
    }

    @Test
    public void transfer_command_in_uppercase() {
        boolean actual = commandValidator.validate("TRANSFER 00000001 12345678 200");
        assertTrue(actual);
    }

    @Test
    public void transferring_account_does_not_exist() {
        boolean actual = commandValidator.validate("transfer 30284038 87654321 200");
        assertFalse(actual);
    }

    @Test
    public void receiving_account_does_not_exist() {
        boolean actual = commandValidator.validate("transfer 12345678 79018305 200");
        assertFalse(actual);
    }

    @Test
    public void amount_is_missing() {
        boolean actual = commandValidator.validate("transfer 12345678 00000001");
        assertFalse(actual);
    }

    @Test
    public void amount_is_not_made_of_digits() {
        boolean actual = commandValidator.validate("transfer 12345678 00000001 invalid");
        assertFalse(actual);
    }

    @Test
    public void misspelled_transfer_command() {
        boolean actual = commandValidator.validate("transferr 12345678 00000001 200");
        assertFalse(actual);
    }

    @Test
    public void transfer_command_with_extra_argument() {
        boolean actual = commandValidator.validate("transfer 12345678 00000001 200 invalid");
        assertFalse(actual);
    }
}