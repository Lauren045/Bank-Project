package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {
    Account checking;
    Account savings;
    Account cd;

    @BeforeEach
    public void setUp() {
        checking = new Checking("10000001", 3.0);
        savings = new Savings("10000002", 1.5);
        cd = new Cd("10000003", 2.1, 2000);
    }

    @Test
    public void get_supplied_apr() {
        double actual = checking.getApr();
        assertEquals(3.0, actual);
    }

    @Test
    public void deposit_50_into_account() {
        checking.deposit(50);
        double actual = checking.getBalance();
        assertEquals(50, actual);
    }

    @Test
    public void deposit_twice_into_same_account() {
        savings.deposit(21.5);
        savings.deposit(27.2);
        double actual = savings.getBalance();
        assertEquals(48.7, actual);
    }

    @Test
    public void withdraw_80_from_account() {
        cd.withdraw(80);
        double actual = cd.getBalance();
        assertEquals(1920, actual);
    }

    @Test
    public void withdraw_twice_in_same_account() {
        cd.withdraw(30.5);
        cd.withdraw(25);
        double actual = cd.getBalance();
        assertEquals(1944.5, actual);
    }

    @Test
    public void withdrawing_more_than_in_account_balance() {
        checking.deposit(20);
        checking.withdraw(30);
        double actual = checking.getBalance();
        assertEquals(0, actual);
    }

    @Test
    public void deducting_fee_from_balance() {
        checking.deposit(50);
        checking.deductFee();
        double actual = checking.getBalance();
        assertEquals(25, actual);
    }

    @Test
    public void deducting_fee_from_balance_less_than_25() {
        checking.deposit(10);
        checking.deductFee();
        double actual = checking.getBalance();
        assertEquals(0, actual);
    }
}