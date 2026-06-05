package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CDTest {

    @Test
    public void cd_account_with_100_balance_created_initially() {
        Account cdAccount = new CD("10000020", 0.4, 100);
        double actual = cdAccount.getBalance();
        assertEquals(100, actual);
    }
}
