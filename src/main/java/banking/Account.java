package banking;

public abstract class Account {
    protected String id;
    protected double apr;
    protected double balance;

    protected int withdrawalsThisMonth = 0;
    protected int age = 0;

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

        withdrawalsThisMonth++;
    }

    public abstract boolean canWithdraw(double withdrawnMoney);

    public abstract void calculateApr();

    public void passTime() {
        calculateApr();

        withdrawalsThisMonth = 0;
        age++;
    }
}