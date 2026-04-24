public class TransactionThread extends Thread {

    private BankAccount account;
    private String transactionType;
    private double amount;

    public TransactionThread(
            BankAccount account,
            String transactionType,
            double amount) {

        this.account = account;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    @Override
    public void run() {

        if (transactionType.equals("deposit")) {

            account.deposit(amount);

        } else if (transactionType.equals("withdraw")) {

            account.withdraw(amount);

        } else if (transactionType.equals("balance")) {

            account.checkBalance();
        }
    }
}