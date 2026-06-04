package banking;

public abstract class Account {
    private String id;
    private double apr;
    private double balance;

    public Account(String id, double apr, double balance) {
        this.id = id;
        this.apr = apr;
        this.balance = balance;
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
    }

    public abstract boolean canWithdraw(double withdrawnMoney);

    public void calculateApr() {
        double aprDecimal = apr / 100;
        aprDecimal /= 12;
        double interest = aprDecimal * balance;
        balance += interest;
    }
}