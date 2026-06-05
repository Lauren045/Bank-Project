package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankTest {

    Bank bank;
    Account checking;
    Account savings;
    Account cd;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking = new Checking("10000010", 3.0);
        savings = new Savings("10000011", 1.5);
        cd = new CD("10000001", 2.1, 2000);
    }

    @Test
    public void bank_created_initially_with_no_accounts() {
        assertTrue(bank.getAccounts().isEmpty());
    }

    @Test
    public void added_one_account_to_bank() {
        bank.addAccount(checking);
        int actual = bank.getAccounts().size();
        assertEquals(1, actual);
    }

    @Test
    public void added_two_accounts_to_bank() {
        bank.addAccount(checking);
        bank.addAccount(savings);
        int actual = bank.getAccounts().size();
        assertEquals(2, actual);
    }

    @Test
    public void get_specific_account_from_bank() {
        bank.addAccount(savings);
        Account actual = bank.getAccount("10000011");
        assertEquals(savings, actual);
    }

    @Test
    public void deposit_money_to_correct_account_by_id() {
        bank.addAccount(checking);
        bank.depositMoneyById("10000010", 100);
        double actual = checking.getBalance();
        assertEquals(100, actual);
    }

    @Test
    public void deposit_money_twice_by_id() {
        bank.addAccount(checking);
        bank.depositMoneyById("10000010", 20);
        bank.depositMoneyById("10000010", 10);
        double actual = checking.getBalance();
        assertEquals(30, actual);
    }

    @Test
    public void withdraw_money_from_correct_account_by_id() {
        bank.addAccount(savings);
        bank.depositMoneyById("10000011", 100);
        bank.withdrawMoneyById("10000011", 20);
        double actual = savings.getBalance();
        assertEquals(80, actual);
    }

    @Test
    public void withdraw_money_twice_by_id() {
        bank.addAccount(savings);
        bank.depositMoneyById("10000011", 50);
        bank.withdrawMoneyById("10000011", 10);
        bank.withdrawMoneyById("10000011", 15.5);
        double actual = savings.getBalance();
        assertEquals(24.5, actual);
    }

    @Test
    public void calculate_apr_for_checking_once() {
        bank.addAccount(checking);
        bank.depositMoneyById("10000010", 500);
        bank.passTime(1);
        Account account = bank.getAccount("10000010");
        double actual = account.getBalance();
        assertEquals(501.25, actual);
    }

    @Test
    public void calculate_apr_for_savings_once() {
        bank.addAccount(savings);
        bank.depositMoneyById("10000011", 1000);
        bank.passTime(1);
        Account account = bank.getAccount("10000011");
        double actual = account.getBalance();
        assertEquals(1001.25, actual);
    }

    @Test
    public void calculate_apr_for_cd_once() {
        bank.addAccount(cd);
        bank.passTime(1);
        Account account = bank.getAccount("10000001");
        double actual = account.getBalance();
        assertEquals(2014.0367928937578, actual);
    }

    @Test
    public void calculate_apr_for_checking_3_months() {
        bank.addAccount(checking);
        bank.depositMoneyById("10000010", 500);
        bank.passTime(3);
        Account account = bank.getAccount("10000010");
        double actual = account.getBalance();
        assertEquals(503.7593828125, actual);
    }

    @Test
    public void calculate_apr_for_savings_3_months() {
        bank.addAccount(savings);
        bank.depositMoneyById("10000011", 1000);
        bank.passTime(3);
        Account account = bank.getAccount("10000011");
        double actual = account.getBalance();
        assertEquals(1003.754689453125, actual);
    }

    @Test
    public void calculate_apr_for_cd_3_months() {
        bank.addAccount(cd);
        bank.passTime(3);
        Account account = bank.getAccount("10000001");
        double actual = account.getBalance();
        assertEquals(2042.4066174361683, actual);
    }

    @Test
    public void deduct_25_from_balance_of_100_with_calculated_apr() {
        bank.addAccount(checking);
        checking.deposit(50);
        bank.passTime(1);
        double actual = checking.getBalance();
        assertEquals(25.0625, actual);
    }

    @Test
    public void close_account_when_balance_is_0() {
        bank.addAccount(checking);
        bank.passTime(1);
        Account account = bank.getAccount("10000010");
        assertEquals(null, account);
    }

    @Test
    public void close_account_after_deducting_fee() {
        bank.addAccount(checking);
        bank.depositMoneyById("10000010", 20);
        bank.passTime(2);
        Account account = bank.getAccount("10000010");
        assertEquals(null, account);
    }
}