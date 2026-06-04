package banking;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public Map<String, Account> getAccounts() {
        return accounts;
    }

    public Account getAccount(String id) {
        return accounts.get(id);
    }

    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    public void depositMoneyById(String id, double depositedMoney) {
        accounts.get(id).deposit(depositedMoney);
    }

    public void withdrawMoneyById(String id, double withdrawnMoney) {
        accounts.get(id).withdraw(withdrawnMoney);
    }

    public void passTime(int months) {
        for (int i = 0; i < months; i++) {
            for (Account account : accounts.values()) {
                if (account instanceof CD) {
                    for (int j = 0; j < 4; j ++) {
                        account.calculateApr();
                    }
                } else {
                    account.calculateApr();
                }
            }
        }
    }
}