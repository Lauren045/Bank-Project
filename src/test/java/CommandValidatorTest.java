import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommandValidatorTest {
    CommandValidator commandValidator;
    CreationValidator creationValidator;

    @BeforeEach
    public void setUp() {
        creationValidator = new CreationValidator();
        commandValidator = new CommandValidator(creationValidator);
    }

    @Test
    public void valid_create_checking_command() {
        boolean actual = commandValidator.validate("create checking 00000001 1.0");
        assertTrue(actual);
    }

    @Test
    public void valid_create_savings_command() {
        boolean actual = commandValidator.validate("create savings 12345678 2");
        assertTrue(actual);
    }

    @Test
    public void valid_create_cd_command() {
        boolean actual = commandValidator.validate("create cd 12345678 5.5 1500");
        assertTrue(actual);
    }

    @Test
    public void completely_invalid_command() {
        boolean actual = commandValidator.validate("Hello World");
        assertFalse(actual);
    }

    @Test
    public void invalid_empty_command() {
        boolean actual = commandValidator.validate("");
        assertFalse(actual);
    }

    @Test
    public void invalid_command_that_does_not_start_with_create() {
        boolean actual = commandValidator.validate("checking 12345678 2.5");
        assertFalse(actual);
    }

    @Test
    public void invalid_command_with_no_account_type() {
        boolean actual = commandValidator.validate("create 12345678 2.5");
        assertFalse(actual);
    }

    @Test
    public void create_checking_with_no_id_or_apr() {
        boolean actual = commandValidator.validate("create checking");
        assertFalse(actual);
    }

    @Test
    public void create_savings_with_no_id_or_apr() {
        boolean actual = commandValidator.validate("create savings");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_id_or_apr() {
        boolean actual = commandValidator.validate("create cd");
        assertFalse(actual);
    }

    @Test
    public void create_checking_with_no_id() {
        boolean actual = commandValidator.validate("create checking 1.0");
        assertFalse(actual);
    }

    @Test
    public void create_savings_with_no_id() {
        boolean actual = commandValidator.validate("create savings 1.5");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_id() {
        boolean actual = commandValidator.validate("create cd 2000 2.5");
        assertFalse(actual);
    }

    @Test
    public void create_checking_with_no_apr() {
        boolean actual = commandValidator.validate("create checking 00000001");
        assertFalse(actual);
    }

    @Test
    public void create_savings_with_no_apr() {
        boolean actual = commandValidator.validate("create savings 00000001");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_apr() {
        boolean actual = commandValidator.validate("create cd 00000010 1500");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_balance() {
        boolean actual = commandValidator.validate("create cd 12345678 2.5");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_id_and_balance() {
        boolean actual = commandValidator.validate("create cd 2.0");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_id_and_apr() {
        boolean actual = commandValidator.validate("create cd 1500");
        assertFalse(actual);
    }

    @Test
    public void create_cd_with_no_apr_and_balance() {
        boolean actual = commandValidator.validate("create cd 12345678");
        assertFalse(actual);
    }

    // do maximum and minimum boundaries for all accounts
    // case insensetive is valid; Hello and hello are same
    // create cd with a decimal balance
    // apr is not a number
    // cd has a negative balance
}