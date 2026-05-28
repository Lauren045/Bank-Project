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

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking1 = new Checking("12345678", 2.5);
        checking2 = new Checking("87654321", 3.0);
        savings1 = new Savings("00000001", 5.0);
        savings2 = new Savings("10000000", 6.5);
        bank.addAccount(checking1);
        bank.addAccount(checking2);
        bank.addAccount(savings1);
        bank.addAccount(savings2);
        commandValidator = new CommandValidator(bank);
    }

    @Test
    public void transfer_from_checking_to_checking() {
        boolean actual = commandValidator.validate("transfer 12345678 87654321 200");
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
}