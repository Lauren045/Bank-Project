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

    @Test
    public void calculate_apr_for_savings() {
        Account savings = new Savings("10000001", 1.5);
        savings.deposit(1000);
        savings.calculateApr();
        double actual = savings.getBalance();
        assertEquals(1001.25, actual);
    }
}