package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SavingsTest {

    @Test
    public void savings_account_balance_when_created_initially() {
        Account savings = new Savings("10000006", 0.8);
        double actual = savings.getBalance();
        assertEquals(0, actual);
    }
}
