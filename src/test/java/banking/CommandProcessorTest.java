package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandProcessorTest {
    Bank bank;
    CommandProcessor commandProcessor;
    Account checking1;
    Account checking2;
    Account savings1;
    Account savings2;
    Account cd;

    @BeforeEach
    public void setUp() {
        checking1 = new Checking("12345678", 3);
        checking2 = new Checking("87654321", 4.5);
        savings1 = new Savings("00000001", 5.0);
        savings2 = new Savings("10000000", 6.0);
        cd = new CD("10000001", 4.5, 1000);
        bank = new Bank();
        bank.addAccount(checking1);
        bank.addAccount(checking2);
        bank.addAccount(savings1);
        bank.addAccount(savings2);
        bank.addAccount(cd);
        commandProcessor = new CommandProcessor(bank);
    }

    @Test
    public void create_checking_account() {
        commandProcessor.process("create checking 10000000 1.0");
        Account account = bank.getAccount("10000000");
        String id = account.getId();
        double apr = account.getApr();
        assertEquals("10000000", id);
        assertEquals(1.0, apr);
    }

    @Test
    public void create_savings_account() {
        commandProcessor.process("create savings 10000001 5.5");
        Account account = bank.getAccount("10000001");
        String id = account.getId();
        double apr = account.getApr();
        assertEquals("10000001", id);
        assertEquals(5.5, apr);
    }

    @Test
    public void create_cd_account() {
        commandProcessor.process("create cd 10000002 6.5 1500");
        Account account = bank.getAccount("10000002");
        String id = account.getId();
        double apr = account.getApr();
        double balance = account.getBalance();
        assertEquals("10000002", id);
        assertEquals(6.5, apr);
        assertEquals(1500, balance);
    }

    @Test
    public void deposit_100_into_newly_created_checking() {
        commandProcessor.process("deposit 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(100, actual);
    }

    @Test
    public void deposit_500_into_newly_created_savings() {
        commandProcessor.process("deposit 00000001 500");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(500, actual);
    }

    @Test
    public void deposit_double_into_account() {
        commandProcessor.process("deposit 00000001 500.25");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(500.25, actual);
    }

    @Test
    public void deposit_multiple_times_into_checking() {
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("deposit 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(600, actual);
    }

    @Test
    public void deposit_multiple_times_into_savings() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("deposit 00000001 400");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(900, actual);
    }

    @Test
    public void withdraw_100_from_checking() {
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("withdraw 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(400, actual);
    }

    @Test
    public void withdraw_100_from_savings() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 100");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(400, actual);
    }

    @Test
    public void withdraw_balance_from_cd() {
        commandProcessor.process("withdraw 10000001 1500");
        Account account = bank.getAccount("10000001");
        double actual = account.getBalance();
        assertEquals(0, actual);
    }

    @Test
    public void withdraw_double_from_account() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 20.2");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(479.8, actual);
    }

    @Test
    public void withdraw_whole_balance() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 500");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(0, actual);
    }

    @Test
    public void withdraw_more_than_balance() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 1000");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(0, actual);
    }

    @Test
    public void withdraw_multiple_times() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 100");
        commandProcessor.process("withdraw 00000001 200");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(200, actual);
    }

    @Test
    public void transfer_from_checking_to_savings() {
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("transfer 12345678 00000001 200");
        Account fromAccount = bank.getAccount("12345678");
        Account toAccount = bank.getAccount("00000001");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(300, fromBalance);
        assertEquals(200, toBalance);
    }

    @Test
    public void transfer_from_checking_to_checking() {
        commandProcessor.process("deposit 12345678 800");
        commandProcessor.process("transfer 12345678 87654321 300");
        Account fromAccount = bank.getAccount("12345678");
        Account toAccount = bank.getAccount("87654321");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(500, fromBalance);
        assertEquals(300, toBalance);
    }

    @Test
    public void transfer_from_savings_to_savings() {
        commandProcessor.process("deposit 00000001 1000");
        commandProcessor.process("transfer 00000001 10000000 400");
        Account fromAccount = bank.getAccount("00000001");
        Account toAccount = bank.getAccount("10000000");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(600, fromBalance);
        assertEquals(400, toBalance);
    }

    @Test
    public void transfer_from_savings_to_checking() {
        commandProcessor.process("deposit 00000001 700");
        commandProcessor.process("transfer 00000001 12345678 250");
        Account fromAccount = bank.getAccount("00000001");
        Account toAccount = bank.getAccount("12345678");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(450, fromBalance);
        assertEquals(250, toBalance);
    }

    @Test
    public void transfer_multiple_times() {
        commandProcessor.process("deposit 00000001 1000");
        commandProcessor.process("transfer 00000001 12345678 30");
        commandProcessor.process("transfer 00000001 12345678 100");
        Account fromAccount = bank.getAccount("00000001");
        Account toAccount = bank.getAccount("12345678");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(870, fromBalance);
        assertEquals(130, toBalance);
    }

    @Test
    public void transfer_more_than_balance() {
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("transfer 00000001 12345678 600");
        Account fromAccount = bank.getAccount("00000001");
        Account toAccount = bank.getAccount("12345678");
        double fromBalance = fromAccount.getBalance();
        double toBalance = toAccount.getBalance();
        assertEquals(0, fromBalance);
        assertEquals(500, toBalance);
    }

    @Test
    public void calculate_apr_for_checking_for_1_month() {
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("pass 1");
        double actual = checking1.getBalance();
        assertEquals(501.25, actual);
    }

    @Test
    public void calculate_apr_for_savings_for_1_month() {
        commandProcessor.process("deposit 00000001 1000");
        commandProcessor.process("pass 1");
        double actual = savings1.getBalance();
        assertEquals(1004.1666666666666, actual);
    }

    @Test
    public void calculate_apr_for_cd_for_1_month() {
        commandProcessor.process("pass 1");
        double actual = cd.getBalance();
        assertEquals(1015.084586135254, actual);
    }
}