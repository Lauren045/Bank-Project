package banking;

public class Checking extends Account {

    public static final double CHECKING_DEFAULT_BALANCE = 0;

    public Checking(String id, double apr) {
        super(id, apr, CHECKING_DEFAULT_BALANCE);
    }

    @Override
    public boolean canDeposit(double depositedMoney) {
        return (depositedMoney >= 0 && depositedMoney <= 1000);
    }

    @Override
    public boolean canWithdraw(double withdrawnMoney) {
        return (withdrawnMoney >= 0 && withdrawnMoney <= 400);
    }

    @Override
    public void calculateApr() {
        double aprDecimal = apr / 100;
        aprDecimal /= 12;
        double interest = aprDecimal * balance;
        balance += interest;
    }
}