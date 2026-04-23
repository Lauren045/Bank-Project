public class Checking extends Account {

    public static final double CHECKING_DEFAULT_BALANCE = 0;

    public Checking(int id, double apr) {
        super(id, apr, CHECKING_DEFAULT_BALANCE);
    }
}