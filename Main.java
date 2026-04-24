public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();

        bank.createAccount(
                101,
                "Hrushikesh",
                10000
        );

        BankAccount account =
                bank.getAccount(101);

        TransactionThread t1 =
                new TransactionThread(
                        account,
                        "withdraw",
                        3000
                );

        TransactionThread t2 =
                new TransactionThread(
                        account,
                        "deposit",
                        2000
                );

        TransactionThread t3 =
                new TransactionThread(
                        account,
                        "withdraw",
                        5000
                );

        t1.start();
        t2.start();
        t3.start();
    }
}