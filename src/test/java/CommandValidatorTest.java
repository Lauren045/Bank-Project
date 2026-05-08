import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommandValidatorTest {
    Bank bank;
    CommandValidator commandValidator;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        commandValidator = new CommandValidator(bank);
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
    public void valid_command_that_is_in_uppercase() {
        boolean actual = commandValidator.validate("CREATE CHECKING 12345678 5.5");
        assertTrue(actual);
    }

    @Test
    public void creating_checking_with_apr_of_0() {
        boolean actual = commandValidator.validate("create checking 00000001 0");
        assertTrue(actual);
    }

    @Test
    public void creating_savings_with_apr_of_0() {
        boolean actual = commandValidator.validate("create savings 00000001 0");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_apr_of_0() {
        boolean actual = commandValidator.validate("create cd 00000001 0 2000");
        assertTrue(actual);
    }

    @Test
    public void creating_account_with_apr_as_integer() {
        boolean actual = commandValidator.validate("create checking 00000001 5");
        assertTrue(actual);
    }

    @Test
    public void creating_checking_with_apr_of_0_point_1() {
        boolean actual = commandValidator.validate("create checking 00000001 0.1");
        assertTrue(actual);
    }

    @Test
    public void creating_savings_with_apr_of_0_point_1() {
        boolean actual = commandValidator.validate("create savings 00000001 0.1");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_apr_of_0_point_1() {
        boolean actual = commandValidator.validate("create cd 00000001 0.1 1500");
        assertTrue(actual);
    }

    @Test
    public void creating_checking_with_apr_of_9_point_9() {
        boolean actual = commandValidator.validate("create checking 00000001 9.9");
        assertTrue(actual);
    }

    @Test
    public void creating_savings_with_apr_of_9_point_9() {
        boolean actual = commandValidator.validate("create savings 00000001 9.9");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_apr_of_9_point_9() {
        boolean actual = commandValidator.validate("create cd 00000001 9.9 2000");
        assertTrue(actual);
    }

    @Test
    public void creating_checking_with_apr_of_10() {
        boolean actual = commandValidator.validate("create checking 00000001 10");
        assertTrue(actual);
    }

    @Test
    public void creating_savings_with_apr_of_10() {
        boolean actual = commandValidator.validate("create savings 00000001 10");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_apr_of_10() {
        boolean actual = commandValidator.validate("create cd 00000001 10 1500");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_balance_of_1000() {
        boolean actual = commandValidator.validate("create cd 00000001 10 1000");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_balance_of_1001() {
        boolean actual = commandValidator.validate("create cd 00000001 10 1001");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_balance_of_9999() {
        boolean actual = commandValidator.validate("create cd 00000001 10 9999");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_balance_of_10000() {
        boolean actual = commandValidator.validate("create cd 00000001 10 10000");
        assertTrue(actual);
    }

    @Test
    public void creating_cd_with_decimal_balance() {
        boolean actual = commandValidator.validate("create cd 00000001 10 1500.55");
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

    @Test
    public void creating_account_with_id_not_made_of_digits() {
        boolean actual = commandValidator.validate("create checking inval_id 2.5");
        assertFalse(actual);
    }

    @Test
    public void creating_account_with_id_less_than_8_digits() {
        boolean actual = commandValidator.validate("create savings 123 1.5");
        assertFalse(actual);
    }

    @Test
    public void creating_account_with_id_more_than_8_digits() {
        boolean actual = commandValidator.validate("create savings 123456789 1.5");
        assertFalse(actual);
    }

    @Test
    public void creating_checking_with_negative_apr() {
        boolean actual = commandValidator.validate("create checking 12345678 -0.1");
        assertFalse(actual);
    }

    @Test
    public void creating_savings_with_negative_apr() {
        boolean actual = commandValidator.validate("create savings 12345678 -0.1");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_negative_apr() {
        boolean actual = commandValidator.validate("create cd 12345678 -0.1 2000");
        assertFalse(actual);
    }

    @Test
    public void creating_checking_with_apr_more_than_10() {
        boolean actual = commandValidator.validate("create checking 12345678 10.1");
        assertFalse(actual);
    }

    @Test
    public void creating_savings_with_apr_more_than_10() {
        boolean actual = commandValidator.validate("create savings 12345678 10.1");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_apr_more_than_10() {
        boolean actual = commandValidator.validate("create cd 12345678 10.1 1500");
        assertFalse(actual);
    }

    @Test
    public void creating_account_with_apr_not_as_number() {
        boolean actual = commandValidator.validate("create savings 00000001 invalid");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_balance_of_999() {
        boolean actual = commandValidator.validate("create cd 12345678 5.0 999");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_balance_of_10001() {
        boolean actual = commandValidator.validate("create cd 12345678 5.0 10001");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_negative_balance() {
        boolean actual = commandValidator.validate("create cd 12345678 5.0 -1");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_balance_not_as_number() {
        boolean actual = commandValidator.validate("create cd 12345678 5.0 invalid");
        assertFalse(actual);
    }

    @Test
    public void creating_account_with_type_that_does_not_exist() {
        boolean actual = commandValidator.validate("create ira 12345678 5.0");
        assertFalse(actual);
    }

    @Test
    public void misspelling_the_create_command() {
        boolean actual = commandValidator.validate("crate checking 12345678 5.0");
        assertFalse(actual);
    }

    @Test
    public void creating_checking_with_extra_argument() {
        boolean actual = commandValidator.validate("create checking 12345678 5.0 1500");
        assertFalse(actual);
    }

    @Test
    public void creating_savings_with_extra_argument() {
        boolean actual = commandValidator.validate("create savings 12345678 5.0 1500");
        assertFalse(actual);
    }

    @Test
    public void creating_cd_with_extra_argument() {
        boolean actual = commandValidator.validate("create cd 12345678 5.0 1500 my_account");
        assertFalse(actual);
    }

    @Test
    public void creating_account_with_id_that_already_exists() {
        Checking checking = new Checking("12345678", 2.5);
        bank.addAccount(checking);
        boolean actual = commandValidator.validate("create savings 12345678 1.5");
        assertFalse(actual);
    }
}