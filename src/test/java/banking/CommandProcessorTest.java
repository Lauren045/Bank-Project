package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandProcessorTest {
    Bank bank;
    CommandProcessor commandProcessor;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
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
        commandProcessor.process("create checking 12345678 1.0");
        commandProcessor.process("deposit 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(100, actual);
    }

    @Test
    public void deposit_500_into_newly_created_savings() {
        commandProcessor.process("create savings 00000001 4.5");
        commandProcessor.process("deposit 00000001 500");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(500, actual);
    }

    @Test
    public void deposit_multiple_times_into_checking() {
        commandProcessor.process("create checking 12345678 1.0");
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("deposit 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(600, actual);
    }

    @Test
    public void deposit_multiple_times_into_savings() {
        commandProcessor.process("create savings 00000001 4.5");
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("deposit 00000001 400");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(900, actual);
    }

    @Test
    public void withdraw_100_from_checking() {
        commandProcessor.process("create checking 12345678 1.0");
        commandProcessor.process("deposit 12345678 500");
        commandProcessor.process("withdraw 12345678 100");
        Account account = bank.getAccount("12345678");
        double actual = account.getBalance();
        assertEquals(400, actual);
    }

    @Test
    public void withdraw_100_from_savings() {
        commandProcessor.process("create savings 00000001 5.0");
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 100");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(400, actual);
    }

    @Test
    public void withdraw_whole_balance() {
        commandProcessor.process("create savings 00000001 5.0");
        commandProcessor.process("deposit 00000001 500");
        commandProcessor.process("withdraw 00000001 500");
        Account account = bank.getAccount("00000001");
        double actual = account.getBalance();
        assertEquals(0, actual);
    }
}