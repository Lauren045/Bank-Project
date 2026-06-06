package banking;

public class Cd extends Account {

    public Cd(String id, double apr, double balance) {
        super(id, apr, balance);
    }

    @Override
    public boolean canDeposit(double depositedMoney) {
        return false;
    }

    @Override
    public boolean canWithdraw(double withdrawnMoney) {
        return (withdrawnMoney >= balance && age >= 12);
    }

    @Override
    public void calculateApr() {
        for (int i = 0; i < 4; i++) {
            double aprDecimal = apr / 100;
            aprDecimal /= 12;
            double interest = aprDecimal * balance;
            balance += interest;
        }
    }
}