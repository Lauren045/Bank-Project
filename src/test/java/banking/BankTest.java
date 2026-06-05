package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankTest {

    Bank bank;
    Account checking;
    Account savings;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        checking = new Checking("10000010", 0.5);
        savings = new Savings("10000011", 0.8);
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
}
