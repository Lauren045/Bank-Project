package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckingTest {

    @Test
    public void checking_account_balance_when_created_initially() {
        Account checking = new Checking("10000005", 0.5);
        double actual = checking.getBalance();
        assertEquals(0, actual);
    }
}
