package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PassTimeValidatorTest {

    Bank bank;
    CommandValidator commandValidator;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandValidator = new CommandValidator(bank);
    }

    @Test
    public void valid_pass_time_command() {
        boolean actual = commandValidator.validate("pass 5");
        assertTrue(actual);
    }

    @Test
    public void pass_command_in_uppercase() {
        boolean actual = commandValidator.validate("PASS 10");
        assertTrue(actual);
    }

    @Test
    public void pass_0_months() {
        boolean actual = commandValidator.validate("pass 0");
        assertFalse(actual);
    }

    @Test
    public void pass_1_month() {
        boolean actual = commandValidator.validate("pass 1");
        assertTrue(actual);
    }

    @Test
    public void pass_2_months() {
        boolean actual = commandValidator.validate("pass 2");
        assertTrue(actual);
    }

    @Test
    public void pass_59_months() {
        boolean actual = commandValidator.validate("pass 59");
        assertTrue(actual);
    }

    @Test
    public void pass_60_months() {
        boolean actual = commandValidator.validate("pass 60");
        assertTrue(actual);
    }

    @Test
    public void pass_61_months() {
        boolean actual = commandValidator.validate("pass 61");
        assertFalse(actual);
    }

    @Test
    public void misspelled_pass_command() {
        boolean actual = commandValidator.validate("pas 20");
        assertFalse(actual);
    }

    @Test
    public void pass_with_missing_months() {
        boolean actual = commandValidator.validate("pass");
        assertFalse(actual);
    }

    @Test
    public void pass_with_months_as_double() {
        boolean actual = commandValidator.validate("pass 30.5");
        assertFalse(actual);
    }

    @Test
    public void pass_with_months_as_string() {
        boolean actual = commandValidator.validate("pass months");
        assertFalse(actual);
    }

    @Test
    public void pass_with_extra_argument() {
        boolean actual = commandValidator.validate("pass 15 invalid");
        assertFalse(actual);
    }
}