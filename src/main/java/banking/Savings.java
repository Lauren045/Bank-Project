package banking;

public class Savings extends Account {

    public static final double SAVINGS_DEFAULT_BALANCE = 0;

    public Savings(String id, double apr) {
        super(id, apr, SAVINGS_DEFAULT_BALANCE);
    }

    @Override
    public boolean canDeposit(double depositedMoney) {
        return (depositedMoney >= 0 && depositedMoney <= 2500);
    }

    @Override
    public boolean canWithdraw(double withdrawnMoney) {
        return (withdrawnMoney >= 0 && withdrawnMoney <= 1000 && withdrawalsThisMonth == 0);
    }

    @Override
    public void calculateApr() {
        double aprDecimal = apr / 100;
        aprDecimal /= 12;
        double interest = aprDecimal * balance;
        balance += interest;
    }
}