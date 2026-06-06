package banking;

public class CommandProcessor {

    private Bank bank;

    public CommandProcessor(Bank bank) {
        this.bank = bank;
    }

    public void process(String command) {
        String[] parsed = command.split(" ");

        String commandType = parsed[0].toLowerCase();

        if (commandType.equals("create")) {
            String accountType = parsed[1].toLowerCase();
            String id = parsed[2];
            double apr = Double.parseDouble(parsed[3]);

            if (accountType.equals("checking")) {
                Account checking = new Checking(id, apr);
                bank.addAccount(checking);
            }

            if (accountType.equals("savings")) {
                Account savings = new Savings(id, apr);
                bank.addAccount(savings);
            }

            if (accountType.equals("cd")) {
                double balance = Double.parseDouble(parsed[4]);
                Account cd = new Cd(id, apr, balance);
                bank.addAccount(cd);
            }
        }

        if (commandType.equals("deposit")) {
            String id = parsed[1];
            double amount = Double.parseDouble(parsed[2]);

            bank.depositMoneyById(id, amount);
            bank.addTransactionToAccountHistory(id, command);
        }

        if (commandType.equals("withdraw")) {
            String id = parsed[1];
            double amount = Double.parseDouble(parsed[2]);

            bank.withdrawMoneyById(id, amount);
            bank.addTransactionToAccountHistory(id, command);
        }

        if (commandType.equals("transfer")) {
            String fromId = parsed[1];
            String toId = parsed[2];
            double amount = Double.parseDouble(parsed[3]);

            Account fromAccount = bank.getAccount(fromId);
            double fromBalance = fromAccount.getBalance();

            bank.withdrawMoneyById(fromId, amount);

            if (amount >= fromBalance) {
                bank.depositMoneyById(toId, fromBalance);
            } else {
                bank.depositMoneyById(toId, amount);
            }

            bank.addTransactionToAccountHistory(fromId, command);
            bank.addTransactionToAccountHistory(toId, command);
        }

        if (commandType.equals("pass")) {
            int months = Integer.parseInt(parsed[1]);

            bank.passTime(months);
        }
    }
}