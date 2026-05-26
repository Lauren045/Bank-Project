package banking;

public class CD extends Account {

    public CD(String id, double apr, double balance) {
        super(id, apr, balance);
    }

    @Override
    public boolean canDeposit(double depositedMoney) {
        return false;
    }

    @Override
    public boolean canWithdraw(double withdrawnMoney) {
        return (withdrawnMoney >= 0);
    }
}