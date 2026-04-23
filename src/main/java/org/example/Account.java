public abstract class Account {
    private int id;
    private double apr;
    private double balance;

    public Account(int id, double apr, double balance) {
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

    public int getId() {
        return id;
    }

    public void deposit(double depositedMoney) {
        balance += depositedMoney;
    }

    public void withdraw(double withdrawnMoney) {
        if (withdrawnMoney > balance) {
            balance = 0;
        }
        else {
            balance -= withdrawnMoney;
        }
    }
}
