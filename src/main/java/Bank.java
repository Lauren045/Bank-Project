import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<Integer, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public Map<Integer, Account> getAccounts() {
        return accounts;
    }

    public Account getAccount(int id) {
        return accounts.get(id);
    }

    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    public void depositMoneyById(int id, double depositedMoney) {
        accounts.get(id).deposit(depositedMoney);
    }

    public void withdrawMoneyById(int id, double withdrawnMoney) {
        accounts.get(id).withdraw(withdrawnMoney);
    }
}
