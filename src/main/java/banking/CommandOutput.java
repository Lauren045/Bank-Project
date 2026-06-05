package banking;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class CommandOutput {

    private Bank bank;
    //private List<String> output;
    private List<String> invalidCommands;

    public CommandOutput(Bank bank) {
        this.bank = bank;
        //output = new ArrayList<>();
        invalidCommands = new ArrayList<>();
    }

    public List<String> getCommands() {

        List<String> output = new ArrayList<>();

        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);

        for (Account account : bank.getAccounts().values()) {
            output.add(account.getClass().getName() + " " + account.getId() + " " + decimalFormat.format(account.getBalance()) + " " + decimalFormat.format(account.getApr()));
            output.addAll(account.getTransactionHistory());
        }

        output.addAll(invalidCommands);
        return output;
    }

    public void addInvalidCommand(String command) {
        invalidCommands.add(command);
    }
}