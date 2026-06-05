package banking;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts;

    public Bank() {
        accounts = new LinkedHashMap<>();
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

    public void addTransactionToAccountHistory(String id, String transaction) {
        accounts.get(id).addTransaction(transaction);
    }

    public void passTime(int months) {
        for (int i = 0; i < months; i++) {
            accounts.entrySet().removeIf(entry -> entry.getValue().getBalance() == 0);

            accounts.forEach((id, account) -> {
                if (account.getBalance() < 100) {
                    account.deductFee();
                }

                account.passTime();
            });
        }
    }
}