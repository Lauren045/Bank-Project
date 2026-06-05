package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CDTest {

    @Test
    public void cd_account_with_100_balance_created_initially() {
        Account cd = new CD("10000020", 0.4, 100);
        double actual = cd.getBalance();
        assertEquals(100, actual);
    }

    @Test
    public void calculate_apr_for_cd() {
        Account cd = new CD("10000020", 2.1, 2000);
        cd.calculateApr();
        double actual = cd.getBalance();
        assertEquals(2014.0367928937578, actual);
    }
}