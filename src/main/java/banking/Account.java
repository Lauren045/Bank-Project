package banking;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected String id;
    protected double apr;
    protected double balance;

    protected int withdrawalsThisMonth = 0;
    protected int age = 0;

    protected List<String> transactionHistory;

    public Account(String id, double apr, double balance) {
        this.id = id;
        this.apr = apr;
        this.balance = balance;
        this.transactionHistory = new ArrayList<String>();
    }

    public double getBalance() {
        return balance;
    }

    public double getApr() {
        return apr;
    }

    public String getId() {
        return id;
    }

    public void deposit(double depositedMoney) {
        balance += depositedMoney;
    }

    public abstract boolean canDeposit(double depositedMoney);

    public void withdraw(double withdrawnMoney) {
        if (withdrawnMoney >= balance) {
            balance = 0;
        }
        else {
            balance -= withdrawnMoney;
        }

        withdrawalsThisMonth++;
    }

    public abstract boolean canWithdraw(double withdrawnMoney);

    public abstract void calculateApr();

    public void passTime() {
        calculateApr();

        withdrawalsThisMonth = 0;
        age++;
    }

    public void deductFee() {
        if (balance <= 25) {
            balance = 0;
        } else {
            balance -= 25;
        }
    }

    public void addTransaction(String command) {
        transactionHistory.add(command);
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}