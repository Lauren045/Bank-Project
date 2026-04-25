public class Savings extends Account {

    public static final double SAVINGS_DEFAULT_BALANCE = 0;

    public Savings(String id, double apr) {
        super(id, apr, SAVINGS_DEFAULT_BALANCE);
    }
}
